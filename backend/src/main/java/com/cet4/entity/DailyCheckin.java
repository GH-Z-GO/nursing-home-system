package com.cet4.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 每日打卡实体类
 */
@Data
@TableName("daily_checkin")
public class DailyCheckin {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    /** 用户ID */
    private Long userId;
    
    /** 打卡日期 */
    private LocalDate checkinDate;
    
    /** 当日学习单词数 */
    private Integer studyCount;
    
    /** 当日复习单词数 */
    private Integer reviewCount;
    
    /** 学习时长（分钟） */
    private Integer studyDuration;
    
    /** 是否完成目标 0-否 1-是 */
    private Integer isCompleted;
    
    /** 连续打卡天数 */
    private Integer consecutiveDays;
    
    /** 创建时间 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
