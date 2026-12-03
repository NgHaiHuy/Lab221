package repository;

import model.TextCounter;

// Lớp Repository chịu trách nhiệm lưu trữ và truy xuất dữ liệu kết quả đếm
public class CounterRepository {

    // Lưu đối tượng TextCounter vừa xử lý
    private TextCounter textCounter;

    // Constructor không tham số
    public CounterRepository() {
    }

    // Lưu đối tượng TextCounter vào bộ nhớ
    public void save(TextCounter textCounter) {
        this.textCounter = textCounter;
    }

    // Lấy đối tượng TextCounter đang lưu
    public TextCounter find() {
        return textCounter;
    }

    // Kiểm tra dữ liệu có đang trống hay không
    public boolean isEmpty() {
        return textCounter == null;
    }
}
