package com.cet4.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cet4.entity.StudyRecord;
import com.cet4.mapper.StudyRecordMapper;
import com.cet4.service.StudyRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 学习记录Service实现
 */
@Service
public class StudyRecordServiceImpl extends ServiceImpl<StudyRecordMapper, StudyRecord> implements StudyRecordService {
    
    // 艾宾浩斯复习间隔（天）
    private static final int[] REVIEW_INTERVALS = {1, 2, 4, 7, 15, 30};
    
    @Override
    public List<StudyRecord> getTodayReviewWords(Long userId) {
        return baseMapper.selectReviewWords(userId, LocalDateTime.now());
    }
    
    @Override
    public StudyRecord startLearning(Long userId, Long wordId) {
        // 查询是否已有学习记录
        LambdaQueryWrapper<StudyRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StudyRecord::getUserId, userId)
               .eq(StudyRecord::getWordId, wordId);
        StudyRecord record = baseMapper.selectOne(wrapper);
        
        if (record == null) {
            // 新词，创建学习记录
            record = new StudyRecord();
            record.setUserId(userId);
            record.setWordId(wordId);
            record.setStatus(1); // 学习中
            record.setStudyCount(1);
            record.setCorrectCount(0);
            record.setErrorCount(0);
            record.setProficiency(0);
            record.setStage(0);
            record.setNextReviewTime(LocalDateTime.now().plusDays(REVIEW_INTERVALS[0]));
            record.setLastStudyTime(LocalDateTime.now());
            baseMapper.insert(record);
        } else {
            // 已有记录，更新学习次数
            record.setStudyCount(record.getStudyCount() + 1);
            record.setLastStudyTime(LocalDateTime.now());
            baseMapper.updateById(record);
        }
        
        return record;
    }
    
    @Override
    public void updateStudyResult(Long recordId, boolean isCorrect) {
        StudyRecord record = baseMapper.selectById(recordId);
        if (record == null) return;
        
        if (isCorrect) {
            record.setCorrectCount(record.getCorrectCount() + 1);
            // 计算熟练度
            int proficiency = Math.min(100, record.getCorrectCount() * 20);
            record.setProficiency(proficiency);
            
            // 更新记忆阶段
            int newStage = Math.min(REVIEW_INTERVALS.length - 1, record.getStage() + 1);
            record.setStage(newStage);
            
            // 设置下次复习时间
            int days = REVIEW_INTERVALS[newStage];
            record.setNextReviewTime(LocalDateTime.now().plusDays(days));
            
            // 熟练度达到100视为已掌握
            if (proficiency >= 100) {
                record.setStatus(2); // 已掌握
            }
        } else {
            record.setErrorCount(record.getErrorCount() + 1);
            record.setStatus(3); // 生疏
            record.setStage(0); // 重置阶段
            record.setNextReviewTime(LocalDateTime.now().plusDays(1));
        }
        
        baseMapper.updateById(record);
    }
    
    @Override
    public StudyStatistics getStatistics(Long userId) {
        StudyStatistics stats = new StudyStatistics();
        
        // 总单词数
        LambdaQueryWrapper<StudyRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StudyRecord::getUserId, userId);
       // stats.setTotalWords((int) baseMapper.selectCount(wrapper));
        
        // 已掌握
        stats.setMasteredWords(baseMapper.countByUserAndStatus(userId, 2));
        
        // 学习中
        stats.setLearnedWords(baseMapper.countByUserAndStatus(userId, 1));
        
        // 新词（未学习）
        stats.setNewWords(baseMapper.countByUserAndStatus(userId, 0));
        
        // 待复习
        stats.setReviewWords(getTodayReviewWords(userId).size());
        
        return stats;
    }
}
