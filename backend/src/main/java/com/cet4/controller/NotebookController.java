package com.cet4.controller;

import com.cet4.common.Result;
import com.cet4.entity.Notebook;
import com.cet4.service.NotebookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 生词本Controller
 */
@RestController
@RequestMapping("/notebook")
public class NotebookController {
    
    @Autowired
    private NotebookService notebookService;
    
    /**
     * 获取用户生词本
     */
    @GetMapping("/{userId}")
    public Result<List<Notebook>> getNotebook(@PathVariable Long userId) {
        List<Notebook> list = notebookService.getUserNotebook(userId);
        return Result.success(list);
    }
    
    /**
     * 添加到生词本
     */
    @PostMapping("/add")
    public Result<String> addToNotebook(
            @RequestParam Long userId,
            @RequestParam Long wordId,
            @RequestParam(required = false) String note) {
        boolean success = notebookService.addToNotebook(userId, wordId, note);
        if (success) {
            return Result.success("已添加到生词本");
        } else {
            return Result.error("该单词已在生词本中");
        }
    }
    
    /**
     * 从生词本移除
     */
    @PostMapping("/remove")
    public Result<String> removeFromNotebook(
            @RequestParam Long userId,
            @RequestParam Long wordId) {
        boolean success = notebookService.removeFromNotebook(userId, wordId);
        if (success) {
            return Result.success("已从生词本移除");
        } else {
            return Result.error("移除失败");
        }
    }
    
    /**
     * 标记为已掌握
     */
    @PostMapping("/master/{notebookId}")
    public Result<String> markAsMastered(@PathVariable Long notebookId) {
        boolean success = notebookService.markAsMastered(notebookId);
        if (success) {
            return Result.success("已标记为掌握");
        } else {
            return Result.error("操作失败");
        }
    }
}
