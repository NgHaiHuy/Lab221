package dto;

import constants.Constants;
import java.util.Map;

// Đối tượng đóng gói dữ liệu kết quả trả về từ Service sang Controller và View
public class CounterResponseDTO {

    // Lưu số lần xuất hiện của từng từ
    private Map<String, Integer> wordCount;
    // Lưu số lần xuất hiện của từng ký tự
    private Map<Character, Integer> charCount;

    // Constructor không tham số
    public CounterResponseDTO() {
    }

    // Constructor có tham số
    public CounterResponseDTO(Map<String, Integer> wordCount, Map<Character, Integer> charCount) {
        this.wordCount = wordCount;
        this.charCount = charCount;
    }

    // Getter và Setter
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

    // Định dạng kết quả gồm dòng đếm từ và dòng đếm ký tự để View in ra
    @Override
    public String toString() {
        return wordCount + Constants.NEW_LINE + charCount;
    }
}
