package com.cet4.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cet4.entity.WordExample;
import com.cet4.mapper.WordExampleMapper;
import com.cet4.service.WordExampleService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 真题例句Service实现
 */
@Service
public class WordExampleServiceImpl extends ServiceImpl<WordExampleMapper, WordExample> implements WordExampleService {
    
    @Override
    public List<WordExample> getExamplesByWordId(Long wordId) {
        return baseMapper.selectByWordId(wordId);
    }
}
