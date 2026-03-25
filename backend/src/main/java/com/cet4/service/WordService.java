package com.cet4.service;

import com.cet4.entity.Word;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 单词Service接口
 */
public interface WordService extends IService<Word> {
    
    /**
     * 获取随机单词列表
     */
    List<Word> getRandomWords(String category, Integer limit);
    
    /**
     * 获取核心高频词
     */
    List<Word> getCoreWords(Integer limit);
    
    /**
     * 根据单词文本查询
     */
    Word getByWord(String word);
    
    /**
     * 搜索单词
     */
    List<Word> searchWords(String keyword);
}
