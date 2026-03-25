package com.cet4.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cet4.entity.Word;
import com.cet4.mapper.WordMapper;
import com.cet4.service.WordService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 单词Service实现
 */
@Service
public class WordServiceImpl extends ServiceImpl<WordMapper, Word> implements WordService {
    
    @Override
    public List<Word> getRandomWords(String category, Integer limit) {
        return baseMapper.selectRandomWords(category, limit);
    }
    
    @Override
    public List<Word> getCoreWords(Integer limit) {
        return baseMapper.selectCoreWords(limit);
    }
    
    @Override
    public Word getByWord(String word) {
        return baseMapper.selectByWord(word);
    }
    
    @Override
    public List<Word> searchWords(String keyword) {
        LambdaQueryWrapper<Word> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(Word::getWord, keyword)
               .or()
               .like(Word::getTranslation, keyword);
        return baseMapper.selectList(wrapper);
    }
}
