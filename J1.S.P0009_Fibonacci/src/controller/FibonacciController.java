package controller;

import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import service.IFibonacciService;

// Lớp Controller chỉ điều phối gọi Service và trả kết quả về Main (không Scanner, không Validation, không View/System.out)
public class FibonacciController {

    // Phụ thuộc vào interface IFibonacciService thay vì lớp cụ thể (Dependency Inversion)
    private final IFibonacciService fibonacciService;

    // Tiêm IFibonacciService qua constructor (Constructor Injection)
    public FibonacciController(IFibonacciService fibonacciService) {
        this.fibonacciService = fibonacciService;
    }

    // Nhận RequestDTO từ Main -> gọi Service tính dãy Fibonacci -> trả ResponseDTO về cho Main hiển thị
    public FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO) throws Exception {
        FibonacciResponseDTO responseDTO = fibonacciService.generateFibonacci(requestDTO);
        if (responseDTO == null || responseDTO.getSequence() == null || responseDTO.getSequence().isEmpty()) {
            throw new Exception(Message.EMPTY_SEQUENCE);
        }
        return responseDTO;
    }
}
