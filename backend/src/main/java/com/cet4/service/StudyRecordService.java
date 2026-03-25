package com.cet4.service;

import com.cet4.entity.StudyRecord;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 学习记录Service接口
 */
public interface StudyRecordService extends IService<StudyRecord> {
    
    /**
     * 获取用户今日待复习单词
     */
    List<StudyRecord> getTodayReviewWords(Long userId);
    
    /**
     * 开始学习单词
     */
    StudyRecord startLearning(Long userId, Long wordId);
    
    /**
     * 更新学习记录（答对/答错）
     */
    void updateStudyResult(Long recordId, boolean isCorrect);
    
    /**
     * 获取用户学习统计
     */
    StudyStatistics getStatistics(Long userId);
    
    /**
     * 学习统计DTO
     */
    class StudyStatistics {
        private Integer totalWords;      // 总单词数
        private Integer learnedWords;    // 已学习
        private Integer masteredWords;   // 已掌握
        private Integer newWords;        // 新词
        private Integer reviewWords;     // 待复习
        
        // Getters and Setters
        public Integer getTotalWords() { return totalWords; }
        public void setTotalWords(Integer totalWords) { this.totalWords = totalWords; }
        public Integer getLearnedWords() { return learnedWords; }
        public void setLearnedWords(Integer learnedWords) { this.learnedWords = learnedWords; }
        public Integer getMasteredWords() { return masteredWords; }
        public void setMasteredWords(Integer masteredWords) { this.masteredWords = masteredWords; }
        public Integer getNewWords() { return newWords; }
        public void setNewWords(Integer newWords) { this.newWords = newWords; }
        public Integer getReviewWords() { return reviewWords; }
        public void setReviewWords(Integer reviewWords) { this.reviewWords = reviewWords; }
    }
}
