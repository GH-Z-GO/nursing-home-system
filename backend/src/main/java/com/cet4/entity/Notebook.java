package com.cet4.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 生词本实体类
 */
@Data
@TableName("notebook")
public class Notebook {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 用户ID */
    private Long userId;
    
    /** 单词ID */
    private Long wordId;
    
    /** 用户笔记 */
    private String note;
    
    /** 自定义标签 */
    private String tags;
    
    /** 是否已掌握 0-否 1-是 */
    private Integer isMastered;
    
    /** 添加时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime addTime;
}
