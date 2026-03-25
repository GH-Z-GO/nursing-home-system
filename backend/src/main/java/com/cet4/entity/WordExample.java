package com.cet4.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 真题例句实体类
 */
@Data
@TableName("word_example")
public class WordExample {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 关联单词ID */
    private Long wordId;
    
    /** 英文例句 */
    private String exampleEn;
    
    /** 中文翻译 */
    private String exampleCn;
    
    /** 来源：如2024年6月四级真题阅读A */
    private String source;
    
    /** 真题年份 */
    private Integer year;
    
    /** 真题月份 6/12 */
    private Integer month;
    
    /** 题型：阅读/听力/翻译/写作 */
    private String questionType;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
