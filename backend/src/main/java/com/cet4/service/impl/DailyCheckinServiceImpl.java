package com.cet4.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cet4.entity.DailyCheckin;
import com.cet4.entity.User;
import com.cet4.mapper.DailyCheckinMapper;
import com.cet4.mapper.UserMapper;
import com.cet4.service.DailyCheckinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * 每日打卡Service实现
 */
@Service
public class DailyCheckinServiceImpl extends ServiceImpl<DailyCheckinMapper, DailyCheckin> implements DailyCheckinService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    public boolean checkin(Long userId, Integer studyCount, Integer studyDuration) {
        LocalDate today = LocalDate.now();
        
        DailyCheckin checkin = baseMapper.selectByUserAndDate(userId, today);
        if (checkin == null) {
            checkin = new DailyCheckin();
            checkin.setUserId(userId);
            checkin.setCheckinDate(today);
            checkin.setStudyCount(studyCount);
            checkin.setReviewCount(0);
            checkin.setStudyDuration(studyDuration);
            checkin.setIsCompleted(1);
            checkin.setConsecutiveDays(getConsecutiveDays(userId) + 1);
            return baseMapper.insert(checkin) > 0;
        } else {
            checkin.setStudyCount(checkin.getStudyCount() + studyCount);
            checkin.setStudyDuration(checkin.getStudyDuration() + studyDuration);
            return baseMapper.updateById(checkin) > 0;
        }
    }
    
    @Override
    public DailyCheckin getTodayCheckin(Long userId) {
        return baseMapper.selectByUserAndDate(userId, LocalDate.now());
    }
    
    @Override
    public List<DailyCheckin> getMonthCheckin(Long userId, LocalDate month) {
        YearMonth ym = YearMonth.from(month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();
        return baseMapper.selectByMonth(userId, start, end);
    }
    
    @Override
    public Integer getConsecutiveDays(Long userId) {
        // 查询最近的连续打卡记录
        LambdaQueryWrapper<DailyCheckin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DailyCheckin::getUserId, userId)
               .orderByDesc(DailyCheckin::getCheckinDate);
        List<DailyCheckin> list = baseMapper.selectList(wrapper);
        
        if (list.isEmpty()) return 0;
        
        int consecutive = 0;
        LocalDate expectedDate = LocalDate.now();
        
        for (DailyCheckin checkin : list) {
            if (checkin.getCheckinDate().equals(expectedDate) || 
                checkin.getCheckinDate().equals(expectedDate.minusDays(1))) {
                consecutive++;
                expectedDate = checkin.getCheckinDate().minusDays(1);
            } else {
                break;
            }
        }
        
        return consecutive;
    }
    
    @Override
    public void updateStudyStats(Long userId, boolean isNewWord) {
        LocalDate today = LocalDate.now();
        DailyCheckin checkin = baseMapper.selectByUserAndDate(userId, today);
        
        if (checkin == null) {
            checkin = new DailyCheckin();
            checkin.setUserId(userId);
            checkin.setCheckinDate(today);
            checkin.setStudyCount(isNewWord ? 1 : 0);
            checkin.setReviewCount(isNewWord ? 0 : 1);
            checkin.setStudyDuration(5); // 默认5分钟
            
            // 检查是否完成目标
            User user = userMapper.selectById(userId);
            int goal = user != null ? user.getDailyGoal() : 20;
            checkin.setIsCompleted(checkin.getStudyCount() >= goal ? 1 : 0);
            checkin.setConsecutiveDays(getConsecutiveDays(userId));
            
            baseMapper.insert(checkin);
        } else {
            if (isNewWord) {
                checkin.setStudyCount(checkin.getStudyCount() + 1);
            } else {
                checkin.setReviewCount(checkin.getReviewCount() + 1);
            }
            
            // 更新完成状态
            User user = userMapper.selectById(userId);
            int goal = user != null ? user.getDailyGoal() : 20;
            checkin.setIsCompleted(checkin.getStudyCount() >= goal ? 1 : 0);
            
            baseMapper.updateById(checkin);
        }
    }
}
