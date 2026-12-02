package view;

import constants.Message;
import dto.FibonacciResponseDTO;

// Lớp View chịu trách nhiệm hiển thị dãy Fibonacci và thông báo ra màn hình
public class FibonacciView {

    // Dữ liệu kết quả nhận từ Controller
    private FibonacciResponseDTO responseDTO;

    // Gán dữ liệu kết quả để chuẩn bị hiển thị
    public void setResponseDTO(FibonacciResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    // In tiêu đề và toàn bộ dãy số Fibonacci ra console
    public void display() {
        System.out.println(String.format(Message.TITLE_FIBONACCI, responseDTO.getCount()));
        System.out.println(responseDTO);
    }

    // In thông báo hoặc thông báo lỗi ra console
    public void displayMessage(String message) {
        System.out.println(message);
    }
}
