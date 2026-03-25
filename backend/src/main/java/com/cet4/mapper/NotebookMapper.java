package com.cet4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cet4.entity.Notebook;
import org.apache.ibatis.annotations.Mapper;

/**
 * 生词本Mapper
 */
@Mapper
public interface NotebookMapper extends BaseMapper<Notebook> {
}
