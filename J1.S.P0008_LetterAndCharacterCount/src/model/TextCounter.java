package model;

import constants.Constants;
import java.util.Map;

public class TextCounter {

    private String content;
    private Map<String, Integer> wordCount;
    private Map<Character, Integer> charCount;

    public TextCounter() {
    }

    public TextCounter(String content, Map<String, Integer> wordCount, Map<Character, Integer> charCount) {
        this.content = content;
        this.wordCount = wordCount;
        this.charCount = charCount;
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

    @Override
    public String toString() {
        return wordCount + Constants.NEW_LINE + charCount;
    }
}
