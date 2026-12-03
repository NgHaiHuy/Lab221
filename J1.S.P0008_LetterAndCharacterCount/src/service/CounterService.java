package service;

import constants.Constants;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import model.TextCounter;
import repository.CounterRepository;

// Lớp Service chứa toàn bộ logic nghiệp vụ đếm từ và đếm ký tự
public class CounterService {

    // Repository lưu trữ kết quả đếm
    private CounterRepository counterRepository;

    // Constructor khởi tạo Repository
    public CounterService() {
        counterRepository = new CounterRepository();
    }

    // Nhận dữ liệu từ Controller, thực hiện đếm, lưu vào Repository và trả về ResponseDTO
    public CounterResponseDTO countLettersAndCharacters(CounterRequestDTO requestDTO) {
        String content = requestDTO.getContent();
        Map<String, Integer> wordCount = countWords(content);
        Map<Character, Integer> charCount = countCharacters(content);

        // Đóng gói vào Entity và lưu qua Repository
        TextCounter textCounter = new TextCounter(content, wordCount, charCount);
        counterRepository.save(textCounter);

        TextCounter saved = counterRepository.find();
        return new CounterResponseDTO(saved.getWordCount(), saved.getCharCount());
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
}
