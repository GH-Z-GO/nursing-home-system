package com.cet4.service;

import com.cet4.entity.Notebook;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 生词本Service接口
 */
public interface NotebookService extends IService<Notebook> {
    
    /**
     * 添加到生词本
     */
    boolean addToNotebook(Long userId, Long wordId, String note);
    
    /**
     * 从生词本移除
     */
    boolean removeFromNotebook(Long userId, Long wordId);
    
    /**
     * 获取用户生词本
     */
    List<Notebook> getUserNotebook(Long userId);
    
    /**
     * 标记为已掌握
     */
    boolean markAsMastered(Long notebookId);
}
