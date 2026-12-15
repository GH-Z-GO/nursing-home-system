
package com.controller;


import java.util.Arrays;
import java.util.Map;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.annotation.IgnoreAuth;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.ConfigEntity;
import com.service.ConfigService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.ValidatorUtils;

/**
 * 登录相关
 */
@Api(tags = "配置管理")
@RequestMapping("config")
@RestController
public class ConfigController{
	
	@Autowired
	private ConfigService configService;

	/**
     * 列表
     */
    @ApiOperation(value = "获取配置列表（分页）", notes = "传入查询参数以获取配置列表")
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ConfigEntity config){
        EntityWrapper<ConfigEntity> ew = new EntityWrapper<ConfigEntity>();
    	PageUtils page = configService.queryPage(params);
        return R.ok().put("data", page);
    }
    
	/**
     * 列表
     */
    @IgnoreAuth
    /**
     * 不需要认证的配置列表查询
     */
    @ApiOperation(value = "无需认证获取配置列表（分页）", notes = "任何人都可以访问的配置列表查询")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "当前页码", paramType = "query", dataTypeClass = Integer.class),
            @ApiImplicitParam(name = "limit", value = "每页显示数量", paramType = "query", dataTypeClass = Integer.class)
    })
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ConfigEntity config){
        EntityWrapper<ConfigEntity> ew = new EntityWrapper<ConfigEntity>();
    	PageUtils page = configService.queryPage(params);
        return R.ok().put("data", page);
    }

    /**
     * 信息
     */
    @ApiOperation(value = "根据ID获取配置信息", notes = "传入配置ID获取详细信息")
    @ApiImplicitParam(name = "id", value = "配置ID", required = true, dataTypeClass = String.class, paramType = "path")
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") String id){
        ConfigEntity config = configService.selectById(id);
        return R.ok().put("data", config);
    }
    
    /**
     * 详情
     */
    @IgnoreAuth
    @ApiOperation(value = "根据ID获取配置详细信息", notes = "无特殊权限限制的详细信息查询")
//    @ApiImplicitParam(name = "id", value = "配置ID", required = true, dataTypeClass = String.class, paramType = "path")
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") String id){
        ConfigEntity config = configService.selectById(id);
        return R.ok().put("data", config);
    }
    
    /**
     * 根据name获取信息
     */

    @ApiOperation(value = "根据配置名称获取信息", notes = "直接根据配置名称查询配置信息")
    @ApiImplicitParam(name = "name", value = "配置名称", required = true, dataTypeClass = String.class, paramType = "query")
    @RequestMapping("/info")
    public R infoByName(@RequestParam String name){
        ConfigEntity config = configService.selectOne(new EntityWrapper<ConfigEntity>().eq("name", "faceFile"));
        return R.ok().put("data", config);
    }
    
    /**
     * 保存
     */
    @ApiOperation(value = "保存配置信息", notes = "接收JSON格式的配置信息并保存至数据库")
    @RequestMapping("/save")
    public R save(@RequestBody ConfigEntity config){
//    	ValidatorUtils.validateEntity(config);
    	configService.insert(config);
        return R.ok();
    }

    /**
     * 修改
     */
    @ApiOperation(value = "修改配置信息", notes = "接收完整的配置实体JSON数据并更新数据库中的对应记录")
    @ApiImplicitParam(name = "config", value = "配置实体", required = true, dataTypeClass = ConfigEntity.class)
    @RequestMapping("/update")
    public R update(@RequestBody ConfigEntity config){
//        ValidatorUtils.validateEntity(config);
        configService.updateById(config);//全部更新
        return R.ok();
    }

    /**
     * 删除
     */

    @ApiOperation(value = "删除配置", notes = "根据提供的配置ID数组批量删除配置记录")
    @ApiImplicitParam(name = "ids", value = "配置ID数组", required = true, dataTypeClass = Long[].class, allowMultiple = true)
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
    	configService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
}
