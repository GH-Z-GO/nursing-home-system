package com.cet4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cet4.entity.Word;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface WordMapper extends BaseMapper<Word> {

    @Select("SELECT * FROM word WHERE category = #{category} ORDER BY RAND() LIMIT #{limit}")
    List<Word> selectRandomWords(@Param("category") String category, @Param("limit") Integer limit);

    @Select("SELECT * FROM word WHERE is_core = 1 ORDER BY frequency DESC LIMIT #{limit}")
    List<Word> selectCoreWords(@Param("limit") Integer limit);

    @Select("SELECT * FROM word WHERE word = #{word}")
    Word selectByWord(@Param("word") String word);

    // ✅ 添加 SQL 注解
    @Select("SELECT COUNT(*) FROM word")
    int count();

    @Select("SELECT COUNT(*) FROM word")
    int getTotalCount();

//    void batchInsert(List<Word> words);

    // ❌ 建议删除 batchInsert 方法，直接使用 MyBatis-Plus 的 saveBatch()
}