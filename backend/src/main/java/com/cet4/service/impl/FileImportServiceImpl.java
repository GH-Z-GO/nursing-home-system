package com.cet4.service.impl;

import com.cet4.entity.CustomWord;
import com.cet4.entity.ImportRecord;
import com.cet4.mapper.CustomWordMapper;
import com.cet4.mapper.ImportRecordMapper;
import com.cet4.service.FileImportService;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.io.IOUtils;

/**
 * 文件导入Service实现
 */
@Slf4j
@Service
public class FileImportServiceImpl implements FileImportService {
    
    @Autowired
    private ImportRecordMapper importRecordMapper;
    
    @Autowired
    private CustomWordMapper customWordMapper;
    
    // 匹配单词行的正则：单词 [音标] 释义
    private static final Pattern WORD_PATTERN = Pattern.compile(
        "^([a-zA-Z][a-zA-Z\\-]*)\\s*(\\[[^\\]]*\\])?\\s*(.*)$"
    );
    
    @Override
    public ImportResult importWords(MultipartFile file, Long userId) {
        ImportResult result = new ImportResult();
        List<WordItem> words = new ArrayList<>();
        
        // 创建导入记录
        ImportRecord record = new ImportRecord();
        record.setUserId(userId);
        record.setFileName(file.getOriginalFilename());
        record.setStatus(0); // 处理中
        importRecordMapper.insert(record);
        
        try {
            String filename = file.getOriginalFilename();
            String extension = filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
            
            switch (extension) {
                case "xlsx":
                case "xls":
                    words = parseExcel(file.getInputStream());
                    record.setFileType("excel");
                    break;
                case "docx":
                case "doc":
                    words = parseWord(file.getInputStream());
                    record.setFileType("word");
                    break;
                case "pdf":
                    words = parsePdf(file.getInputStream());
                    record.setFileType("pdf");
                    break;
                case "txt":
                    words = parseTxt(file.getInputStream());
                    record.setFileType("txt");
                    break;
                default:
                    throw new IllegalArgumentException("不支持的文件格式: " + extension);
            }
            
            // 保存导入的单词
            int successCount = 0;
            for (WordItem item : words) {
                if (item.getWord() != null && !item.getWord().trim().isEmpty()) {
                    CustomWord customWord = new CustomWord();
                    customWord.setImportId(record.getId());
                    customWord.setUserId(userId);
                    customWord.setWord(item.getWord().trim());
                    customWord.setPhonetic(item.getPhonetic());
                    customWord.setTranslation(item.getTranslation());
                    customWord.setExample(item.getExample());
                    customWord.setIsSynced(0);
                    customWordMapper.insert(customWord);
                    successCount++;
                }
            }
            
            // 更新导入记录
            record.setWordCount(words.size());
            record.setSuccessCount(successCount);
            record.setStatus(1); // 成功
            importRecordMapper.updateById(record);
            
            result.setSuccess(true);
            result.setMessage("导入成功，共导入 " + successCount + " 个单词");
            result.setWords(words);
            result.setTotalCount(words.size());
            result.setSuccessCount(successCount);
            
        } catch (Exception e) {
            log.error("导入文件失败", e);
            record.setStatus(2); // 失败
            record.setErrorMsg(e.getMessage());
            importRecordMapper.updateById(record);
            
            result.setSuccess(false);
            result.setMessage("导入失败: " + e.getMessage());
        }
        
        return result;
    }
    
    /**
     * 解析Excel文件
     */
    private List<WordItem> parseExcel(InputStream is) throws Exception {
        List<WordItem> words = new ArrayList<>();
        Workbook workbook = new XSSFWorkbook(is);
        Sheet sheet = workbook.getSheetAt(0);
        
        for (Row row : sheet) {
            if (row.getRowNum() == 0) continue; // 跳过表头
            
            WordItem item = new WordItem();
            Cell wordCell = row.getCell(0);
            Cell phoneticCell = row.getCell(1);
            Cell transCell = row.getCell(2);
            Cell exampleCell = row.getCell(3);
            
            if (wordCell != null) {
                item.setWord(getCellValue(wordCell));
                item.setPhonetic(phoneticCell != null ? getCellValue(phoneticCell) : "");
                item.setTranslation(transCell != null ? getCellValue(transCell) : "");
                item.setExample(exampleCell != null ? getCellValue(exampleCell) : "");
                words.add(item);
            }
        }
        
        workbook.close();
        return words;
    }
    
    /**
     * 解析Word文件
     */
    private List<WordItem> parseWord(InputStream is) throws Exception {
        List<WordItem> words = new ArrayList<>();
        XWPFDocument document = new XWPFDocument(is);
        
        for (XWPFParagraph paragraph : document.getParagraphs()) {
            String text = paragraph.getText().trim();
            if (text.isEmpty()) continue;
            
            WordItem item = parseWordLine(text);
            if (item != null) {
                words.add(item);
            }
        }
        
        document.close();
        return words;
    }
    


    /**
     * 解析PDF文件
     */
    private List<WordItem> parsePdf(InputStream is) throws Exception {
        List<WordItem> words = new ArrayList<>();
        byte[] pdfBytes = IOUtils.toByteArray(is);
        PDDocument document = new PDDocument();
        //document = PDDocument.load(pdfBytes);

        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(document);

        String[] lines = text.split("\\r?\\n");
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) continue;

            WordItem item = parseWordLine(line);
            if (item != null) {
                words.add(item);
            }
        }

        document.close();
        return words;
    }


    /**
     * 解析TXT文件
     */
    private List<WordItem> parseTxt(InputStream is) throws Exception {
        List<WordItem> words = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"));
        String line;
        
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            
            WordItem item = parseWordLine(line);
            if (item != null) {
                words.add(item);
            }
        }
        
        reader.close();
        return words;
    }
    
    /**
     * 解析单行文本，提取单词信息
     */
    private WordItem parseWordLine(String line) {
        // 尝试匹配：单词 音标 释义 的格式
        Matcher matcher = WORD_PATTERN.matcher(line);
        if (matcher.find()) {
            WordItem item = new WordItem();
            item.setWord(matcher.group(1));
            item.setPhonetic(matcher.group(2) != null ? matcher.group(2) : "");
            item.setTranslation(matcher.group(3));
            return item;
        }
        
        // 简单处理：第一个单词作为单词，后面作为释义
        String[] parts = line.split("\\s+", 2);
        if (parts.length > 0 && parts[0].matches("[a-zA-Z][a-zA-Z\\-]*")) {
            WordItem item = new WordItem();
            item.setWord(parts[0]);
            item.setTranslation(parts.length > 1 ? parts[1] : "");
            return item;
        }
        
        return null;
    }
    
    /**
     * 获取单元格值
     */
    private String getCellValue(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
}
