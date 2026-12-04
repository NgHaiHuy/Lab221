package model;

// Lớp thực thể (Entity) chỉ lưu dữ liệu gốc là chuỗi nội dung cần đếm
public class TextCounter {

    // Chuỗi gốc người dùng nhập vào
    private String content;

    // Constructor không tham số
    public TextCounter() {
    }

    // Constructor có tham số
    public TextCounter(String content) {
        this.content = content;
    }

    // Getter và Setter
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    // Trả về chuỗi nội dung đang lưu
    @Override
    public String toString() {
        return content;
    }
}
