package com.cet4.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 单词实体类
 */
@Data
@TableName("word")
public class Word {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 单词文本 */
    private String word;
    
    /** 英式音标 */
    private String phoneticUk;
    
    /** 美式音标 */
    private String phoneticUs;
    
    /** 中文释义（JSON格式，支持多义词） */
    private String translation;
    
    /** 英文释义 */
    private String definition;
    
    /** 难度等级 1-5 */
    private Integer difficulty;
    
    /** 词库分类：cet4-考纲词汇, core-核心高频词, custom-自定义 */
    private String category;
    
    /** 考频（近3年真题出现次数） */
    private Integer frequency;
    
    /** 标签，如：高频,阅读,听力 */
    private String tags;
    
    /** 是否核心词 0-否 1-是 */
    private Integer isCore;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    public void setExample(String s) {
    }

    public void setExampleTranslation(String s) {
    }

    public void setWordText(String datum) {
    }

    public void setMeaning(String datum) {
    }

    public void setVariation(String datum) {
    }

    public String getWordText() {
        return "";
    }

    public Object getMeaning() {
        return null;
    }

    public Object getVariation() {
        return null;
    }
}
