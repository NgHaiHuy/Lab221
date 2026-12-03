package controller;

import constants.Constants;
import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import service.IFibonacciService;
import utils.Validation;
import view.IFibonacciView;

// Lớp Controller nhận yêu cầu và điều phối giữa Service với View (SRP & DIP)
public class FibonacciController {

    // Phụ thuộc vào interface thay vì lớp cụ thể (Dependency Inversion)
    private final IFibonacciService fibonacciService;
    private final IFibonacciView fibonacciView;

    // Tiêm IFibonacciService và IFibonacciView qua constructor (Constructor Injection)
    public FibonacciController(IFibonacciService fibonacciService, IFibonacciView fibonacciView) {
        this.fibonacciService = fibonacciService;
        this.fibonacciView = fibonacciView;
    }

    // Luồng chính: kiểm tra số lượng -> gọi Service tính -> đẩy kết quả sang View hiển thị
    public void run() {
        try {
            // Kiểm tra số lượng phần tử hợp lệ rồi đóng gói vào RequestDTO
            int count = Validation.validatePositiveInteger(Constants.FIBONACCI_COUNT);
            FibonacciRequestDTO requestDTO = new FibonacciRequestDTO(count);

            // Gửi yêu cầu sang Service để tính dãy Fibonacci
            FibonacciResponseDTO responseDTO = fibonacciService.generateFibonacci(requestDTO);
            if (responseDTO == null || responseDTO.getSequence() == null || responseDTO.getSequence().isEmpty()) {
                throw new Exception(Message.EMPTY_SEQUENCE);
            }

            // Gửi kết quả sang View để in ra màn hình
            fibonacciView.setResponseDTO(responseDTO);
            fibonacciView.display();
        } catch (Exception e) {
            // Nếu có lỗi thì nhờ View hiển thị thông báo lỗi
            fibonacciView.displayMessage(e.getMessage());
        }
    }
}
