package service;

import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;

// Interface quy định nghiệp vụ lưu Repository và tính dãy Fibonacci (DIP & OCP)
public interface IFibonacciService {

    // Lưu dữ liệu từ Request vào Repository rồi lấy ra tính dãy Fibonacci và trả về ResponseDTO
    FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO);
}
