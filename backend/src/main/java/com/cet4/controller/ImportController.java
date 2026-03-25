package com.cet4.controller;

import com.cet4.common.Result;
import com.cet4.service.FileImportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * 文件导入Controller
 */
@RestController
@RequestMapping("/import")
public class ImportController {
    
    @Autowired
    private FileImportService fileImportService;
    
    /**
     * 导入单词文件
     * @param file 支持Word(.docx)、Excel(.xlsx)、PDF(.pdf)、TXT(.txt)
     * @param userId 用户ID
     */
    @PostMapping("/words")
    public Result<FileImportService.ImportResult> importWords(
            @RequestParam("file") MultipartFile file,
            @RequestParam Long userId) {
        
        if (file.isEmpty()) {
            return Result.badRequest("请选择文件");
        }
        
        // 检查文件类型
        String filename = file.getOriginalFilename();
        if (filename == null) {
            return Result.badRequest("文件名无效");
        }
        
        String extension = filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
        if (!isValidExtension(extension)) {
            return Result.badRequest("不支持的文件格式，请上传 Word/Excel/PDF/TXT 文件");
        }
        
        FileImportService.ImportResult result = fileImportService.importWords(file, userId);
        
        if (result.isSuccess()) {
            return Result.success("导入成功", result);
        } else {
            return Result.error(result.getMessage());
        }
    }
    
    /**
     * 检查文件扩展名是否有效
     */
    private boolean isValidExtension(String extension) {
        return extension.matches("^(xlsx|xls|docx|doc|pdf|txt)$");
    }
}
