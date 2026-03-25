package com.cet4.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 导入记录实体类
 */
@Data
@TableName("import_record")
public class ImportRecord {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 用户ID */
    private Long userId;
    
    /** 文件名 */
    private String fileName;
    
    /** 文件类型：word/excel/pdf/image */
    private String fileType;
    
    /** 文件存储路径 */
    private String filePath;
    
    /** 导入单词数 */
    private Integer wordCount;
    
    /** 成功导入数 */
    private Integer successCount;
    
    /** 失败数 */
    private Integer failCount;
    
    /** 状态：0-处理中, 1-成功, 2-失败 */
    private Integer status;
    
    /** 错误信息 */
    private String errorMsg;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
