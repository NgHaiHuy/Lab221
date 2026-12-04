package service;

import constants.Constants;
import constants.Message;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import model.TextCounter;
import repository.CounterRepository;
import utils.Validation;

// Lớp Service validate dữ liệu đầu vào, lưu vào Repository rồi lấy từ Repository ra để tính toán
public class CounterService {

    // Repository lưu trữ dữ liệu và kết quả đếm
    private CounterRepository counterRepository;

    // Constructor khởi tạo Repository
    public CounterService() {
        counterRepository = new CounterRepository();
    }

    // Validate request -> lưu dữ liệu vào Repository -> lấy từ Repository ra đếm -> trả về ResponseDTO
    public CounterResponseDTO countLettersAndCharacters(CounterRequestDTO requestDTO) throws Exception {
        if (requestDTO == null) {
            throw new Exception(Message.EMPTY_INPUT);
        }
        // Kiểm tra dữ liệu đầu vào bằng Validation ngay tại Service
        String validContent = Validation.getString(requestDTO.getContent());

        // Lưu dữ liệu đầu vào từ Request vào Repository trước
        TextCounter inputData = new TextCounter();
        inputData.setContent(validContent);
        counterRepository.save(inputData);

        // Lấy dữ liệu từ Repository ra để thực hiện tính toán
        TextCounter stored = counterRepository.find();
        Map<String, Integer> wordCount = countWords(stored.getContent());
        Map<Character, Integer> charCount = countCharacters(stored.getContent());

        // Cập nhật kết quả vào Repository và trả về ResponseDTO
        stored.setWordCount(wordCount);
        stored.setCharCount(charCount);
        counterRepository.save(stored);

        return new CounterResponseDTO(stored.getWordCount(), stored.getCharCount());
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
