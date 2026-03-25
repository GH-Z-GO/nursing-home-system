package com.cet4.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 文件导入Service接口
 */
public interface FileImportService {
    
    /**
     * 导入单词文件（Word/Excel/PDF）
     * @param file 上传的文件
     * @param userId 用户ID
     * @return 导入的单词列表
     */
    ImportResult importWords(MultipartFile file, Long userId);
    
    /**
     * 导入结果
     */
    class ImportResult {
        private boolean success;
        private String message;
        private List<WordItem> words;
        private Integer totalCount;
        private Integer successCount;
        
        // Getters and Setters
        public boolean isSuccess() { return success; }
        public void setSuccess(boolean success) { this.success = success; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public List<WordItem> getWords() { return words; }
        public void setWords(List<WordItem> words) { this.words = words; }
        public Integer getTotalCount() { return totalCount; }
        public void setTotalCount(Integer totalCount) { this.totalCount = totalCount; }
        public Integer getSuccessCount() { return successCount; }
        public void setSuccessCount(Integer successCount) { this.successCount = successCount; }
    }
    
    /**
     * 单词项
     */
    class WordItem {
        private String word;
        private String phonetic;
        private String translation;
        private String example;
        
        // Getters and Setters
        public String getWord() { return word; }
        public void setWord(String word) { this.word = word; }
        public String getPhonetic() { return phonetic; }
        public void setPhonetic(String phonetic) { this.phonetic = phonetic; }
        public String getTranslation() { return translation; }
        public void setTranslation(String translation) { this.translation = translation; }
        public String getExample() { return example; }
        public void setExample(String example) { this.example = example; }
    }
}
