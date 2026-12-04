package controller;

import constants.Constants;
import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import service.IFibonacciService;
import view.IFibonacciView;

// Lớp Controller nhận yêu cầu và điều phối giữa Service với View (không gọi Validation)
public class FibonacciController {

    // Phụ thuộc vào interface thay vì lớp cụ thể (Dependency Inversion)
    private final IFibonacciService fibonacciService;
    private final IFibonacciView fibonacciView;

    // Tiêm IFibonacciService và IFibonacciView qua constructor (Constructor Injection)
    public FibonacciController(IFibonacciService fibonacciService, IFibonacciView fibonacciView) {
        this.fibonacciService = fibonacciService;
        this.fibonacciView = fibonacciView;
    }

    // Luồng chính: đóng gói RequestDTO -> gọi Service xử lý -> đẩy kết quả sang View hiển thị
    public void run() {
        try {
            // Đóng gói số lượng phần tử vào RequestDTO, không validate tại Controller
            FibonacciRequestDTO requestDTO = new FibonacciRequestDTO(Constants.FIBONACCI_COUNT);

            // Gửi yêu cầu sang Service để validate, lưu vào Repository và tính dãy Fibonacci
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
