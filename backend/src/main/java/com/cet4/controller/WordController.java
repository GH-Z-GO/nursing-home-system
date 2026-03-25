package com.cet4.controller;

import com.cet4.common.Result;
import com.cet4.entity.Word;
import com.cet4.entity.WordExample;
import com.cet4.service.WordExampleService;
import com.cet4.service.WordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 单词Controller
 */
@RestController
@RequestMapping("/word")
public class WordController {
    
    @Autowired
    private WordService wordService;
    
    @Autowired
    private WordExampleService wordExampleService;
    
    /**
     * 获取单词列表
     */
    @GetMapping("/list")
    public Result<List<Word>> list(
            @RequestParam(defaultValue = "cet4") String category,
            @RequestParam(defaultValue = "20") Integer limit) {
        List<Word> words = wordService.getRandomWords(category, limit);
        return Result.success(words);
    }
    
    /**
     * 获取核心高频词
     */
    @GetMapping("/core")
    public Result<List<Word>> coreWords(@RequestParam(defaultValue = "50") Integer limit) {
        List<Word> words = wordService.getCoreWords(limit);
        return Result.success(words);
    }
    
    /**
     * 根据ID获取单词详情
     */
    @GetMapping("/{id}")
    public Result<Word> getById(@PathVariable Long id) {
        Word word = wordService.getById(id);
        if (word == null) {
            return Result.notFound("单词不存在");
        }
        return Result.success(word);
    }
    
    /**
     * 根据单词文本查询
     */
    @GetMapping("/search")
    public Result<Word> getByWord(@RequestParam String word) {
        Word result = wordService.getByWord(word);
        if (result == null) {
            return Result.notFound("单词不存在");
        }
        return Result.success(result);
    }
    
    /**
     * 模糊搜索单词
     */
    @GetMapping("/search/like")
    public Result<List<Word>> search(@RequestParam String keyword) {
        List<Word> words = wordService.searchWords(keyword);
        return Result.success(words);
    }
    
    /**
     * 获取单词的真题例句
     */
    @GetMapping("/{id}/examples")
    public Result<List<WordExample>> getExamples(@PathVariable Long id) {
        List<WordExample> examples = wordExampleService.getExamplesByWordId(id);
        return Result.success(examples);
    }
    
    /**
     * 获取单词完整信息（含例句）
     */
    @GetMapping("/{id}/detail")
    public Result<Map<String, Object>> getDetail(@PathVariable Long id) {
        Word word = wordService.getById(id);
        if (word == null) {
            return Result.notFound("单词不存在");
        }
        
        List<WordExample> examples = wordExampleService.getExamplesByWordId(id);
        
        Map<String, Object> detail = new HashMap<>();
        detail.put("word", word);
        detail.put("examples", examples);
        
        return Result.success(detail);
    }
}
