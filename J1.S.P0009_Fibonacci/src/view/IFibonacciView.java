package view;

import dto.FibonacciResponseDTO;

// Interface quy định các thao tác hiển thị dãy Fibonacci ra màn hình (DIP & ISP)
public interface IFibonacciView {

    // Gán dữ liệu kết quả để chuẩn bị hiển thị
    void setResponseDTO(FibonacciResponseDTO responseDTO);

    // Hiển thị tiêu đề và dãy số Fibonacci
    void display();

    // Hiển thị thông báo hoặc thông báo lỗi
    void displayMessage(String message);
}
