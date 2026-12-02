package model;

import constants.Constants;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

// Lớp Model chứa dữ liệu và xử lý logic đếm từ, đếm ký tự
public class CounterModel {

    // Chuỗi gốc cần đếm
    private String content;
    // Kết quả đếm số lần xuất hiện của từng từ
    private Map<String, Integer> wordCount;
    // Kết quả đếm số lần xuất hiện của từng ký tự
    private Map<Character, Integer> charCount;

    // Constructor không tham số
    public CounterModel() {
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

    // Nhận dữ liệu yêu cầu từ Controller, thực hiện đếm và trả kết quả qua ResponseDTO
    public CounterResponseDTO countLettersAndCharacters(CounterRequestDTO requestDTO) {
        this.content = requestDTO.getContent();
        this.wordCount = countWords(this.content);
        this.charCount = countCharacters(this.content);
        return new CounterResponseDTO(this.wordCount, this.charCount);
    }

    // Tách chuỗi thành từng từ bằng StringTokenizer và đếm số lần xuất hiện
    private Map<String, Integer> countWords(String text) {
        Map<String, Integer> result = new HashMap<>();
        StringTokenizer tokenizer = new StringTokenizer(text);
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            // Nếu từ đã có thì tăng lên 1, chưa có thì gán bằng 1
            if (result.containsKey(token)) {
                result.put(token, result.get(token) + Constants.INITIAL_COUNT);
            } else {
                result.put(token, Constants.INITIAL_COUNT);
            }
        }
        return result;
    }

    // Duyệt từng ký tự trong chuỗi (bỏ qua khoảng trắng) và đếm số lần xuất hiện
    private Map<Character, Integer> countCharacters(String text) {
        Map<Character, Integer> result = new HashMap<>();
        for (char ch : text.toCharArray()) {
            // Bỏ qua khoảng trắng
            if (Character.isWhitespace(ch)) {
                continue;
            }
            // Nếu ký tự đã có thì tăng lên 1, chưa có thì gán bằng 1
            if (result.containsKey(ch)) {
                result.put(ch, result.get(ch) + Constants.INITIAL_COUNT);
            } else {
                result.put(ch, Constants.INITIAL_COUNT);
            }
        }
        return result;
    }

    // Trả về chuỗi kết quả đếm từ và đếm ký tự
    @Override
    public String toString() {
        return wordCount + Constants.NEW_LINE + charCount;
    }
}
