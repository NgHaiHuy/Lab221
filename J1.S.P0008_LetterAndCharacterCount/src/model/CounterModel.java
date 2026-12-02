package model;

import constants.Constants;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class CounterModel {

    private String content;
    private Map<String, Integer> wordCount;
    private Map<Character, Integer> charCount;

    public CounterModel() {
    }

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

    // Process Request Data from Controller and return Response Data
    public CounterResponseDTO countLettersAndCharacters(CounterRequestDTO requestDTO) {
        this.content = requestDTO.getContent();
        this.wordCount = countWords(this.content);
        this.charCount = countCharacters(this.content);
        return new CounterResponseDTO(this.wordCount, this.charCount);
    }

    private Map<String, Integer> countWords(String text) {
        Map<String, Integer> result = new HashMap<>();
        StringTokenizer tokenizer = new StringTokenizer(text);
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            if (result.containsKey(token)) {
                result.put(token, result.get(token) + Constants.INITIAL_COUNT);
            } else {
                result.put(token, Constants.INITIAL_COUNT);
            }
        }
        return result;
    }

    private Map<Character, Integer> countCharacters(String text) {
        Map<Character, Integer> result = new HashMap<>();
        for (char ch : text.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (result.containsKey(ch)) {
                result.put(ch, result.get(ch) + Constants.INITIAL_COUNT);
            } else {
                result.put(ch, Constants.INITIAL_COUNT);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return wordCount + Constants.NEW_LINE + charCount;
    }
}
