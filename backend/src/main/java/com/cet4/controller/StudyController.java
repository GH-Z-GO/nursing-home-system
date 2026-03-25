package com.cet4.controller;

import com.cet4.common.Result;
import com.cet4.entity.StudyRecord;
import com.cet4.service.StudyRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学习记录Controller
 */
@RestController
@RequestMapping("/study")
public class StudyController {
    
    @Autowired
    private StudyRecordService studyRecordService;
    
    /**
     * 获取今日待复习单词
     */
    @GetMapping("/review/{userId}")
    public Result<List<StudyRecord>> getReviewWords(@PathVariable Long userId) {
        List<StudyRecord> records = studyRecordService.getTodayReviewWords(userId);
        return Result.success(records);
    }
    
    /**
     * 开始学习单词
     */
    @PostMapping("/start")
    public Result<StudyRecord> startLearning(
            @RequestParam Long userId,
            @RequestParam Long wordId) {
        StudyRecord record = studyRecordService.startLearning(userId, wordId);
        return Result.success("开始学习", record);
    }
    
    /**
     * 提交学习结果（答对）
     */
    @PostMapping("/correct/{recordId}")
    public Result<String> markCorrect(@PathVariable Long recordId) {
        studyRecordService.updateStudyResult(recordId, true);
        return Result.success("回答正确，熟练度提升");
    }
    
    /**
     * 提交学习结果（答错）
     */
    @PostMapping("/wrong/{recordId}")
    public Result<String> markWrong(@PathVariable Long recordId) {
        studyRecordService.updateStudyResult(recordId, false);
        return Result.success("回答错误，已加入复习队列");
    }
    
    /**
     * 获取学习统计
     */
    @GetMapping("/statistics/{userId}")
    public Result<StudyRecordService.StudyStatistics> getStatistics(@PathVariable Long userId) {
        StudyRecordService.StudyStatistics stats = studyRecordService.getStatistics(userId);
        return Result.success(stats);
    }
}
