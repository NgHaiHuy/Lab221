package dto;

// Đối tượng đóng gói dữ liệu đầu vào truyền từ Main qua Controller sang Service
public class CounterRequestDTO {

    // Chuỗi nội dung người dùng nhập vào
    private String content;

    // Constructor không tham số
    public CounterRequestDTO() {
    }

    // Constructor có tham số
    public CounterRequestDTO(String content) {
        this.content = content;
    }

    // Getter và Setter
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
