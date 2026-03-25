package com.cet4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cet4.entity.StudyRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 学习记录Mapper
 */
@Mapper
public interface StudyRecordMapper extends BaseMapper<StudyRecord> {
    
    /**
     * 获取用户需要复习的单词
     */
    @Select("SELECT * FROM study_record WHERE user_id = #{userId} AND next_review_time <= #{now} ORDER BY next_review_time")
    List<StudyRecord> selectReviewWords(@Param("userId") Long userId, @Param("now") LocalDateTime now);
    
    /**
     * 获取用户学习统计
     */
    @Select("SELECT COUNT(*) FROM study_record WHERE user_id = #{userId} AND status = #{status}")
    Integer countByUserAndStatus(@Param("userId") Long userId, @Param("status") Integer status);
}
