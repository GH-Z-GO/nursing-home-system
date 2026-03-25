package com.cet4.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cet4.entity.Notebook;
import com.cet4.mapper.NotebookMapper;
import com.cet4.service.NotebookService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 生词本Service实现
 */
@Service
public class NotebookServiceImpl extends ServiceImpl<NotebookMapper, Notebook> implements NotebookService {
    
    @Override
    public boolean addToNotebook(Long userId, Long wordId, String note) {
        // 检查是否已存在
        LambdaQueryWrapper<Notebook> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Notebook::getUserId, userId)
               .eq(Notebook::getWordId, wordId);
        if (baseMapper.selectCount(wrapper) > 0) {
            return false; // 已存在
        }
        
        Notebook notebook = new Notebook();
        notebook.setUserId(userId);
        notebook.setWordId(wordId);
        notebook.setNote(note);
        notebook.setIsMastered(0);
        return baseMapper.insert(notebook) > 0;
    }
    
    @Override
    public boolean removeFromNotebook(Long userId, Long wordId) {
        LambdaQueryWrapper<Notebook> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Notebook::getUserId, userId)
               .eq(Notebook::getWordId, wordId);
        return baseMapper.delete(wrapper) > 0;
    }
    
    @Override
    public List<Notebook> getUserNotebook(Long userId) {
        LambdaQueryWrapper<Notebook> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Notebook::getUserId, userId)
               .orderByDesc(Notebook::getAddTime);
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public boolean markAsMastered(Long notebookId) {
        Notebook notebook = baseMapper.selectById(notebookId);
        if (notebook == null) return false;
        notebook.setIsMastered(1);
        return baseMapper.updateById(notebook) > 0;
    }
}
