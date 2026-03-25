package com.cet4.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 自定义词库单词实体类
 */
@Data
@TableName("custom_word")
public class CustomWord {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 导入记录ID */
    private Long importId;
    
    /** 用户ID */
    private Long userId;
    
    /** 单词 */
    private String word;
    
    /** 音标 */
    private String phonetic;
    
    /** 释义 */
    private String translation;
    
    /** 例句 */
    private String example;
    
    /** 是否已同步到主词库 0-否 1-是 */
    private Integer isSynced;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
