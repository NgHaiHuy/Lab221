package service;

import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;

// Interface quy định nghiệp vụ tính dãy Fibonacci (DIP & OCP)
public interface IFibonacciService {

    // Tính dãy Fibonacci theo số lượng yêu cầu và trả về ResponseDTO
    FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO);
}
