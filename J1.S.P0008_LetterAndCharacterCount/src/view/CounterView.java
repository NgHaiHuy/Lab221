package view;

import dto.CounterResponseDTO;

// Lớp View chịu trách nhiệm hiển thị dữ liệu và thông báo ra màn hình
public class CounterView {

    // Dữ liệu kết quả nhận từ Controller
    private CounterResponseDTO responseDTO;

    // Gán dữ liệu kết quả để chuẩn bị hiển thị
    public void setResponseDTO(CounterResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    // In kết quả đếm từ và ký tự ra console
    public void display() {
        System.out.println(responseDTO);
    }

    // In thông báo nhắc nhập hoặc thông báo lỗi ra console
    public void displayMessage(String message) {
        System.out.println(message);
    }
}
