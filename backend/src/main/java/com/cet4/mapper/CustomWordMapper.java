package com.cet4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cet4.entity.CustomWord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 自定义词库Mapper
 */
@Mapper
public interface CustomWordMapper extends BaseMapper<CustomWord> {
}
