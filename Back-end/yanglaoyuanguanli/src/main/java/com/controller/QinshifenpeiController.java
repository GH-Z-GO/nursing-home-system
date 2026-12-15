
package com.controller;

import java.io.File;
import java.math.BigDecimal;
import java.net.URL;
import java.text.SimpleDateFormat;
import com.alibaba.fastjson.JSONObject;
import java.util.*;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.beans.BeanUtils;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.context.ContextLoader;
import javax.servlet.ServletContext;
import com.service.TokenService;
import com.utils.*;
import java.lang.reflect.InvocationTargetException;

import com.service.DictionaryService;
import org.apache.commons.lang3.StringUtils;
import com.annotation.IgnoreAuth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.entity.*;
import com.entity.view.*;
import com.service.*;
import com.utils.PageUtils;
import com.utils.R;
import com.alibaba.fastjson.*;

/**
 * 寝室分配信息
 * @Api 注解用于类级别，描述控制器的作用
 */
@Api(tags = "寝室分配信息管理接口")
@RestController
@Controller
@RequestMapping("/qinshifenpei")
public class QinshifenpeiController {
    private static final Logger logger = LoggerFactory.getLogger(QinshifenpeiController.class);

    private static final String TABLE_NAME = "qinshifenpei";

    @Autowired
    private QinshifenpeiService qinshifenpeiService;


    @Autowired
    private TokenService tokenService;
    @Autowired
    private DictionaryService dictionaryService;

    //级联表非注册的service
    @Autowired
    private QinshiService qinshiService;
    //注册表service
    @Autowired
    private YonghuService yonghuService;
    @Autowired
    private JiashuService jiashuService;


    /**
    * 后端列表
    */
    @ApiOperation(value = "获取寝室分配信息列表", notes = "分页查询寝室分配信息")
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, HttpServletRequest request){
        logger.debug("page方法:,,Controller:{},,params:{}",this.getClass().getName(),JSONObject.toJSONString(params));
        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永不会进入");
        else if("老人".equals(role))
            params.put("yonghuId",request.getSession().getAttribute("userId"));
        else if("家属".equals(role))
            params.put("jiashuId",request.getSession().getAttribute("userId"));
        CommonUtil.checkMap(params);
        PageUtils page = qinshifenpeiService.queryPage(params);

        //字典表数据转换
        List<QinshifenpeiView> list =(List<QinshifenpeiView>)page.getList();
        for(QinshifenpeiView c:list){
            //修改对应字典表字段
            dictionaryService.dictionaryConvert(c, request);
        }
        return R.ok().put("data", page);
    }

    /**
    * 后端详情
    */
    @ApiOperation(value = "获取寝室分配详情", notes = "根据ID获取寝室分配详细信息")
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id, HttpServletRequest request){
        logger.debug("info方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        QinshifenpeiEntity qinshifenpei = qinshifenpeiService.selectById(id);
        if(qinshifenpei !=null){
            //entity转view
            QinshifenpeiView view = new QinshifenpeiView();
            BeanUtils.copyProperties( qinshifenpei , view );//把实体数据重构到view中
            //级联表 寝室信息
            //级联表
            QinshiEntity qinshi = qinshiService.selectById(qinshifenpei.getQinshiId());
            if(qinshi != null){
            BeanUtils.copyProperties( qinshi , view ,new String[]{ "id", "createTime", "insertTime", "updateTime", "yonghuId"});//把级联的数据添加到view中,并排除id和创建时间字段,当前表的级联注册表
            view.setQinshiId(qinshi.getId());
            }
            //级联表 老人
            //级联表
            YonghuEntity yonghu = yonghuService.selectById(qinshifenpei.getYonghuId());
            if(yonghu != null){
            BeanUtils.copyProperties( yonghu , view ,new String[]{ "id", "createTime", "insertTime", "updateTime", "yonghuId"});//把级联的数据添加到view中,并排除id和创建时间字段,当前表的级联注册表
            view.setYonghuId(yonghu.getId());
            }
            //修改对应字典表字段
            dictionaryService.dictionaryConvert(view, request);
            return R.ok().put("data", view);
        }else {
            return R.error(511,"查不到数据");
        }

    }

    /**
    * 后端保存
    */
    @ApiOperation(value = "保存寝室分配信息", notes = "保存新的寝室分配记录")
    @RequestMapping("/save")
    public R save(@RequestBody QinshifenpeiEntity qinshifenpei, HttpServletRequest request){
        logger.debug("save方法:,,Controller:{},,qinshifenpei:{}",this.getClass().getName(),qinshifenpei.toString());

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永远不会进入");
        else if("老人".equals(role))
            qinshifenpei.setYonghuId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));

        Wrapper<QinshifenpeiEntity> queryWrapper = new EntityWrapper<QinshifenpeiEntity>()
            .eq("yonghu_id", qinshifenpei.getYonghuId())
            .eq("qinshi_id", qinshifenpei.getQinshiId())
            ;

        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        QinshifenpeiEntity qinshifenpeiEntity = qinshifenpeiService.selectOne(queryWrapper);
        if(qinshifenpeiEntity==null){
            qinshifenpei.setInsertTime(new Date());
            qinshifenpei.setCreateTime(new Date());
            qinshifenpeiService.insert(qinshifenpei);

            QinshiEntity qinshiEntity = new QinshiEntity();
            qinshiEntity.setId(qinshifenpei.getQinshiId());
            qinshiEntity.setStatusTypes(2);
            qinshiService.updateById(qinshiEntity);

            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }

    /**
    * 后端修改
    */
    @ApiOperation(value = "修改寝室分配信息", notes = "根据ID修改寝室分配信息")
    @RequestMapping("/update")
    public R update(@RequestBody QinshifenpeiEntity qinshifenpei, HttpServletRequest request) throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        logger.debug("update方法:,,Controller:{},,qinshifenpei:{}",this.getClass().getName(),qinshifenpei.toString());
        QinshifenpeiEntity oldQinshifenpeiEntity = qinshifenpeiService.selectById(qinshifenpei.getId());//查询原先数据

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永远不会进入");
        else if("老人".equals(role))
            qinshifenpei.setYonghuId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));
        //根据字段查询是否有相同数据
        Wrapper<QinshifenpeiEntity> queryWrapper = new EntityWrapper<QinshifenpeiEntity>()
            .notIn("id",qinshifenpei.getId())
            .andNew()
            .eq("yonghu_id", qinshifenpei.getYonghuId())
            .eq("qinshi_id", qinshifenpei.getQinshiId())
            ;

        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        QinshifenpeiEntity qinshifenpeiEntity = qinshifenpeiService.selectOne(queryWrapper);
        if(qinshifenpeiEntity==null){
            qinshifenpeiService.updateById(qinshifenpei);//根据id更新
            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }



    /**
    * 删除
    */
    @ApiOperation(value = "删除寝室分配信息", notes = "根据ID数组批量删除寝室分配记录")
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request){
        logger.debug("delete:,,Controller:{},,ids:{}",this.getClass().getName(),ids.toString());
        List<QinshifenpeiEntity> oldQinshifenpeiList =qinshifenpeiService.selectBatchIds(Arrays.asList(ids));//要删除的数据
        ArrayList<QinshiEntity> qinshiEntities = new ArrayList<>();
        for (QinshifenpeiEntity qinshifenpei:oldQinshifenpeiList) {
            QinshiEntity qinshiEntity = new QinshiEntity();
            qinshiEntity.setId(qinshifenpei.getQinshiId());
            qinshiEntity.setStatusTypes(1);
            qinshiEntities.add(qinshiEntity);
        }
        qinshiService.updateBatchById(qinshiEntities);
        qinshifenpeiService.deleteBatchIds(Arrays.asList(ids));

        return R.ok();
    }
}
