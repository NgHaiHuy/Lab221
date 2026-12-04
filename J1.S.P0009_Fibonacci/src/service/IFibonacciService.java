package service;

import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;

// Interface quy định nghiệp vụ validate, lưu Repository và tính dãy Fibonacci (DIP & OCP)
public interface IFibonacciService {

    // Validate yêu cầu, lưu vào Repository rồi lấy ra tính dãy Fibonacci và trả về ResponseDTO
    FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO) throws Exception;
}
