package service;

import constants.Constants;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import model.TextCounter;

public class CounterService {

    public CounterService() {
    }

    // Count words (using StringTokenizer) and characters (excluding whitespace)
    public CounterResponseDTO countLettersAndCharacters(CounterRequestDTO requestDTO) {
        String content = requestDTO.getContent();
        Map<String, Integer> wordCount = countWords(content);
        Map<Character, Integer> charCount = countCharacters(content);

        TextCounter textCounter = new TextCounter(content, wordCount, charCount);
        return new CounterResponseDTO(textCounter.getWordCount(), textCounter.getCharCount());
    }

    private Map<String, Integer> countWords(String content) {
        Map<String, Integer> wordCount = new HashMap<>();
        StringTokenizer tokenizer = new StringTokenizer(content);
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            if (wordCount.containsKey(token)) {
                wordCount.put(token, wordCount.get(token) + Constants.INITIAL_COUNT);
            } else {
                wordCount.put(token, Constants.INITIAL_COUNT);
            }
        }
        return wordCount;
    }

    private Map<Character, Integer> countCharacters(String content) {
        Map<Character, Integer> charCount = new HashMap<>();
        for (char ch : content.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (charCount.containsKey(ch)) {
                charCount.put(ch, charCount.get(ch) + Constants.INITIAL_COUNT);
            } else {
                charCount.put(ch, Constants.INITIAL_COUNT);
            }
        }
        return charCount;
    }
}
