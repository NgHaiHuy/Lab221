package dto;

public class CounterRequestDTO {

    private String content;

    public CounterRequestDTO() {
    }

    public CounterRequestDTO(String content) {
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
