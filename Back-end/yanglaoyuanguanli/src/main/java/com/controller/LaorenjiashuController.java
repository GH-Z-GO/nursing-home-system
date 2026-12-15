
package com.controller;

import java.io.File;
import java.math.BigDecimal;
import java.net.URL;
import java.text.SimpleDateFormat;

import com.alibaba.fastjson.JSONObject;

import java.util.*;

import io.swagger.annotations.*;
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
 * 老人家属信息
 * 后端接口
 */

@RestController
@Controller
@RequestMapping("/laorenjiashu")
@Api(value = "老人家属信息接口", description = "提供老人家属信息相关的增删改查操作")
public class LaorenjiashuController {
    private static final Logger logger = LoggerFactory.getLogger(LaorenjiashuController.class);

    private static final String TABLE_NAME = "laorenjiashu";

    @Autowired
    private LaorenjiashuService laorenjiashuService;


    @Autowired
    private TokenService tokenService;
    @Autowired
    private DictionaryService dictionaryService;

    //级联表非注册的service
    @Autowired
    private YonghuService yonghuService;
    @Autowired
    private JiashuService jiashuService;


    /**
     * 后端列表
     */
    @ApiOperation(value = "获取老人家属信息列表", notes = "根据条件分页查询老人家属信息")
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, HttpServletRequest request) {
        logger.debug("page方法:,,Controller:{},,params:{}", this.getClass().getName(), JSONObject.toJSONString(params));
        String role = String.valueOf(request.getSession().getAttribute("role"));
        if (false)
            return R.error(511, "永不会进入");
        else if ("老人".equals(role))
            params.put("yonghuId", request.getSession().getAttribute("userId"));
        else if ("家属".equals(role))
            params.put("jiashuId", request.getSession().getAttribute("userId"));
        CommonUtil.checkMap(params);
        PageUtils page = laorenjiashuService.queryPage(params);

        //字典表数据转换
        List<LaorenjiashuView> list = (List<LaorenjiashuView>) page.getList();
        for (LaorenjiashuView c : list) {
            //修改对应字典表字段
            dictionaryService.dictionaryConvert(c, request);
        }
        return R.ok().put("data", page);
    }

    /**
     * 后端详情
     */
    @ApiOperation(value = "获取老人家属信息详情", notes = "根据ID获取老人家属信息详情")
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id, HttpServletRequest request) {
        logger.debug("info方法:,,Controller:{},,id:{}", this.getClass().getName(), id);
        LaorenjiashuEntity laorenjiashu = laorenjiashuService.selectById(id);
        if (laorenjiashu != null) {
            //entity转view
            LaorenjiashuView view = new LaorenjiashuView();
            BeanUtils.copyProperties(laorenjiashu, view);//把实体数据重构到view中
            //级联表 老人
            //级联表
            YonghuEntity yonghu = yonghuService.selectById(laorenjiashu.getYonghuId());
            if (yonghu != null) {
                BeanUtils.copyProperties(yonghu, view, new String[]{"id", "createTime", "insertTime", "updateTime", "jiashuId"
                        , "yonghuId"});//把级联的数据添加到view中,并排除id和创建时间字段,当前表的级联注册表
                view.setYonghuId(yonghu.getId());
            }
            //级联表 家属
            //级联表
            JiashuEntity jiashu = jiashuService.selectById(laorenjiashu.getJiashuId());
            if (jiashu != null) {
                BeanUtils.copyProperties(jiashu, view, new String[]{"id", "createTime", "insertTime", "updateTime", "jiashuId"
                        , "yonghuId"});//把级联的数据添加到view中,并排除id和创建时间字段,当前表的级联注册表
                view.setJiashuId(jiashu.getId());
            }
            //修改对应字典表字段
            dictionaryService.dictionaryConvert(view, request);
            return R.ok().put("data", view);
        } else {
            return R.error(511, "查不到数据");
        }

    }

    /**
     * 后端保存
     */
    @ApiOperation(value = "保存老人家属信息", notes = "保存一个新的老人家属信息记录")
    @RequestMapping("/save")
    public R save(@RequestBody LaorenjiashuEntity laorenjiashu, HttpServletRequest request) {
        logger.debug("save方法:,,Controller:{},,laorenjiashu:{}", this.getClass().getName(), laorenjiashu.toString());

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if (false)
            return R.error(511, "永远不会进入");
        else if ("家属".equals(role))
            laorenjiashu.setJiashuId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));
        else if ("老人".equals(role))
            laorenjiashu.setYonghuId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));

        Wrapper<LaorenjiashuEntity> queryWrapper = new EntityWrapper<LaorenjiashuEntity>()
                .eq("yonghu_id", laorenjiashu.getYonghuId())
                .eq("jiashu_id", laorenjiashu.getJiashuId());

        logger.info("sql语句:" + queryWrapper.getSqlSegment());
        LaorenjiashuEntity laorenjiashuEntity = laorenjiashuService.selectOne(queryWrapper);
        if (laorenjiashuEntity == null) {
            laorenjiashu.setInsertTime(new Date());
            laorenjiashu.setCreateTime(new Date());
            laorenjiashuService.insert(laorenjiashu);
            return R.ok();
        } else {
            return R.error(511, "请不要重复添加");
        }
    }

    /**
     * 后端修改
     */
    @ApiOperation(value = "修改老人家属信息", notes = "根据ID修改老人家属信息")
    @RequestMapping("/update")
    public R update(@RequestBody LaorenjiashuEntity laorenjiashu, HttpServletRequest request) throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        logger.debug("update方法:,,Controller:{},,laorenjiashu:{}", this.getClass().getName(), laorenjiashu.toString());
        LaorenjiashuEntity oldLaorenjiashuEntity = laorenjiashuService.selectById(laorenjiashu.getId());//查询原先数据

        String role = String.valueOf(request.getSession().getAttribute("role"));
//        if(false)
//            return R.error(511,"永远不会进入");
//        else if("家属".equals(role))
//            laorenjiashu.setJiashuId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));
//        else if("老人".equals(role))
//            laorenjiashu.setYonghuId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));
        //根据字段查询是否有相同数据
        Wrapper<LaorenjiashuEntity> queryWrapper = new EntityWrapper<LaorenjiashuEntity>()
                .notIn("id", laorenjiashu.getId())
                .andNew()
                .eq("yonghu_id", laorenjiashu.getYonghuId())
                .eq("jiashu_id", laorenjiashu.getJiashuId())
                .eq("laorenjiashu_types", laorenjiashu.getLaorenjiashuTypes());

        logger.info("sql语句:" + queryWrapper.getSqlSegment());
        LaorenjiashuEntity laorenjiashuEntity = laorenjiashuService.selectOne(queryWrapper);
        if (laorenjiashuEntity == null) {
            laorenjiashuService.updateById(laorenjiashu);//根据id更新
            return R.ok();
        } else {
            return R.error(511, "表中有相同数据");
        }
    }


    /**
     * 删除
     */
    @ApiOperation(value = "删除老人家属信息", notes = "根据ID数组批量删除老人家属信息")
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request) {
        logger.debug("delete:,,Controller:{},,ids:{}", this.getClass().getName(), ids.toString());
        List<LaorenjiashuEntity> oldLaorenjiashuList = laorenjiashuService.selectBatchIds(Arrays.asList(ids));//要删除的数据
        laorenjiashuService.deleteBatchIds(Arrays.asList(ids));

        return R.ok();
    }


    /**
     * 批量上传
     *
     * @param fileName 文件名（实际上应为文件上传的处理逻辑，这里简化处理）
     * @return API响应结果
     */


}
