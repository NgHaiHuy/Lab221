package model;

import constants.Constants;
import java.util.Map;

// Lớp thực thể (Entity) lưu trữ nội dung và kết quả đếm từ, đếm ký tự
public class TextCounter {

    // Chuỗi gốc người dùng nhập vào
    private String content;
    // Số lần xuất hiện của từng từ
    private Map<String, Integer> wordCount;
    // Số lần xuất hiện của từng ký tự
    private Map<Character, Integer> charCount;

    // Constructor không tham số
    public TextCounter() {
    }

    // Constructor có tham số
    public TextCounter(String content, Map<String, Integer> wordCount, Map<Character, Integer> charCount) {
        this.content = content;
        this.wordCount = wordCount;
        this.charCount = charCount;
    }

    // Getter và Setter
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Map<String, Integer> getWordCount() {
        return wordCount;
    }

    public void setWordCount(Map<String, Integer> wordCount) {
        this.wordCount = wordCount;
    }

    public Map<Character, Integer> getCharCount() {
        return charCount;
    }

    public void setCharCount(Map<Character, Integer> charCount) {
        this.charCount = charCount;
    }

    // Trả về chuỗi kết quả đếm từ và đếm ký tự
    @Override
    public String toString() {
        return wordCount + Constants.NEW_LINE + charCount;
    }
}
