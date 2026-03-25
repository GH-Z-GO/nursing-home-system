package com.cet4.controller;

import com.cet4.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 系统Controller
 */
@RestController
@RequestMapping("/system")
public class SystemController {
    
    /**
     * 系统状态检查
     */
    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Map<String, Object> data = new HashMap<>();
        data.put("status", "UP");
        data.put("service", "CET4 Word Learning System");
        data.put("version", "1.0.0");
        return Result.success(data);
    }
    
    /**
     * 获取发音API配置（有道免费接口）
     */
    @GetMapping("/audio-config")
    public Result<Map<String, Object>> getAudioConfig() {
        Map<String, Object> config = new HashMap<>();
        config.put("ukUrl", "https://dict.youdao.com/dictvoice?type=1&audio=");
        config.put("usUrl", "https://dict.youdao.com/dictvoice?type=2&audio=");
        config.put("description", "有道词典免费发音API，无需密钥");
        return Result.success(config);
    }
}
