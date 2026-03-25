package com.cet4.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 学习记录实体类（艾宾浩斯记忆曲线）
 */
@Data
@TableName("study_record")
public class StudyRecord {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 用户ID */
    private Long userId;
    
    /** 单词ID */
    private Long wordId;
    
    /** 状态：0-未学习, 1-学习中, 2-已掌握, 3-生疏 */
    private Integer status;
    
    /** 学习次数 */
    private Integer studyCount;
    
    /** 答对次数 */
    private Integer correctCount;
    
    /** 答错次数 */
    private Integer errorCount;
    
    /** 熟练度 0-100 */
    private Integer proficiency;
    
    /** 下次复习时间（艾宾浩斯） */
    private LocalDateTime nextReviewTime;
    
    /** 最后学习时间 */
    private LocalDateTime lastStudyTime;
    
    /** 记忆阶段：0-新词,1-1天后,2-2天后,3-4天后,4-7天后,5-15天后,6-30天后 */
    private Integer stage;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
    
    /** 更新时间 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
