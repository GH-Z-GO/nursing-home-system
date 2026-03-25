package com.cet4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cet4.entity.DictationRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 听写记录Mapper
 */
@Mapper
public interface DictationRecordMapper extends BaseMapper<DictationRecord> {
}
