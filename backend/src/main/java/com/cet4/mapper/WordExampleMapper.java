package com.cet4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cet4.entity.WordExample;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 真题例句Mapper
 */
@Mapper
public interface WordExampleMapper extends BaseMapper<WordExample> {
    
    /**
     * 根据单词ID获取例句
     */
    @Select("SELECT * FROM word_example WHERE word_id = #{wordId} ORDER BY year DESC")
    List<WordExample> selectByWordId(@Param("wordId") Long wordId);
}
