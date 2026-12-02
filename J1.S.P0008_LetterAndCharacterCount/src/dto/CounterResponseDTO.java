package dto;

import constants.Constants;
import java.util.Map;

public class CounterResponseDTO {

    private Map<String, Integer> wordCount;
    private Map<Character, Integer> charCount;

    public CounterResponseDTO() {
    }

    public CounterResponseDTO(Map<String, Integer> wordCount, Map<Character, Integer> charCount) {
        this.wordCount = wordCount;
        this.charCount = charCount;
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

    @Override
    public String toString() {
        return wordCount + Constants.NEW_LINE + charCount;
    }
}
