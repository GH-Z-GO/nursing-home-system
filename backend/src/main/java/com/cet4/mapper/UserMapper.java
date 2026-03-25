package com.cet4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cet4.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户Mapper
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
}
