package view;

import constants.Message;
import dto.FibonacciResponseDTO;

// Lớp View chịu trách nhiệm hiển thị dãy Fibonacci và thông báo ra console (SRP & LSP)
public class FibonacciView implements IFibonacciView {

    // Dữ liệu kết quả nhận từ Controller
    private FibonacciResponseDTO responseDTO;

    // Gán dữ liệu kết quả để chuẩn bị hiển thị
    @Override
    public void setResponseDTO(FibonacciResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    // In tiêu đề và toàn bộ dãy số Fibonacci ra console
    @Override
    public void display() {
        System.out.println(String.format(Message.TITLE_FIBONACCI, responseDTO.getCount()));
        System.out.println(responseDTO);
    }

    // In thông báo hoặc thông báo lỗi ra console
    @Override
    public void displayMessage(String message) {
        System.out.println(message);
    }
}
