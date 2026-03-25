package com.cet4.service;

import com.cet4.entity.DailyCheckin;
import com.baomidou.mybatisplus.extension.service.IService;

import java.time.LocalDate;
import java.util.List;

/**
 * 每日打卡Service接口
 */
public interface DailyCheckinService extends IService<DailyCheckin> {
    
    /**
     * 今日打卡
     */
    boolean checkin(Long userId, Integer studyCount, Integer studyDuration);
    
    /**
     * 获取今日打卡状态
     */
    DailyCheckin getTodayCheckin(Long userId);
    
    /**
     * 获取月打卡记录
     */
    List<DailyCheckin> getMonthCheckin(Long userId, LocalDate month);
    
    /**
     * 获取连续打卡天数
     */
    Integer getConsecutiveDays(Long userId);
    
    /**
     * 更新学习统计（学习单词时调用）
     */
    void updateStudyStats(Long userId, boolean isNewWord);
}
