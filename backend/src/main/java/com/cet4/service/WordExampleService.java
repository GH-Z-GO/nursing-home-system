package com.cet4.service;

import com.cet4.entity.WordExample;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * 真题例句Service接口
 */
public interface WordExampleService extends IService<WordExample> {
    
    /**
     * 获取单词的真题例句
     */
    List<WordExample> getExamplesByWordId(Long wordId);
}
