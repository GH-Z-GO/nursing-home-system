package com.cet4.controller;

import com.cet4.common.Result;
import com.cet4.entity.DailyCheckin;
import com.cet4.service.DailyCheckinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 打卡Controller
 */
@RestController
@RequestMapping("/checkin")
public class CheckinController {
    
    @Autowired
    private DailyCheckinService dailyCheckinService;
    
    /**
     * 今日打卡
     */
    @PostMapping("/{userId}")
    public Result<String> checkin(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "0") Integer studyCount,
            @RequestParam(defaultValue = "0") Integer studyDuration) {
        boolean success = dailyCheckinService.checkin(userId, studyCount, studyDuration);
        if (success) {
            return Result.success("打卡成功");
        } else {
            return Result.error("打卡失败");
        }
    }
    
    /**
     * 获取今日打卡状态
     */
    @GetMapping("/today/{userId}")
    public Result<DailyCheckin> getTodayCheckin(@PathVariable Long userId) {
        DailyCheckin checkin = dailyCheckinService.getTodayCheckin(userId);
        return Result.success(checkin);
    }
    
    /**
     * 获取月打卡记录
     */
    @GetMapping("/month/{userId}")
    public Result<List<DailyCheckin>> getMonthCheckin(
            @PathVariable Long userId,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM") LocalDate month) {
        List<DailyCheckin> list = dailyCheckinService.getMonthCheckin(userId, month);
        return Result.success(list);
    }
    
    /**
     * 获取连续打卡天数
     */
    @GetMapping("/consecutive/{userId}")
    public Result<Map<String, Object>> getConsecutiveDays(@PathVariable Long userId) {
        Integer days = dailyCheckinService.getConsecutiveDays(userId);
        Map<String, Object> result = new HashMap<>();
        result.put("consecutiveDays", days);
        return Result.success(result);
    }
}
