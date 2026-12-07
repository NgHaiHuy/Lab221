package controller;

import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import service.IFibonacciService;
import view.IFibonacciView;

// Lớp Controller chỉ điều phối dữ liệu giữa Service và View (không nhận input, không gọi Validation)
public class FibonacciController {

    // Phụ thuộc vào interface thay vì lớp cụ thể (Dependency Inversion)
    private final IFibonacciService fibonacciService;
    private final IFibonacciView fibonacciView;

    // Tiêm IFibonacciService và IFibonacciView qua constructor (Constructor Injection)
    public FibonacciController(IFibonacciService fibonacciService, IFibonacciView fibonacciView) {
        this.fibonacciService = fibonacciService;
        this.fibonacciView = fibonacciView;
    }

    // Nhận RequestDTO từ Main -> gọi Service tính dãy Fibonacci -> đẩy kết quả sang View hiển thị
    public void displayFibonacci(FibonacciRequestDTO requestDTO) throws Exception {
        FibonacciResponseDTO responseDTO = fibonacciService.generateFibonacci(requestDTO);
        if (responseDTO == null || responseDTO.getSequence() == null || responseDTO.getSequence().isEmpty()) {
            throw new Exception(Message.EMPTY_SEQUENCE);
        }
        fibonacciView.setResponseDTO(responseDTO);
        fibonacciView.display();
    }
}
