package service;

import constants.Constants;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Fibonacci;
import repository.IFibonacciRepository;

// Lớp Service chứa toàn bộ logic đệ quy tính dãy Fibonacci (SRP, OCP, DIP)
public class FibonacciService implements IFibonacciService {

    // Phụ thuộc vào interface IFibonacciRepository thay vì lớp cụ thể (DIP)
    private final IFibonacciRepository fibonacciRepository;

    // Tiêm IFibonacciRepository qua constructor (Constructor Injection)
    public FibonacciService(IFibonacciRepository fibonacciRepository) {
        this.fibonacciRepository = fibonacciRepository;
    }

    // Nhận yêu cầu từ Controller, tính dãy Fibonacci, lưu vào Repository và trả về ResponseDTO
    @Override
    public FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO) {
        int count = requestDTO.getCount();
        // Mảng lưu tạm kết quả đã tính giúp hàm đệ quy chạy nhanh hơn
        long[] memo = new long[count];
        Arrays.fill(memo, Constants.UNCOMPUTED);

        List<Long> sequence = new ArrayList<>();
        // Tính lần lượt từng số từ vị trí 0 đến count - 1
        for (int i = 0; i < count; i++) {
            sequence.add(findFibonacci(i, memo));
        }

        // Lưu kết quả vào Repository và trả về ResponseDTO
        Fibonacci fibonacci = new Fibonacci(count, sequence);
        fibonacciRepository.save(fibonacci);

        Fibonacci saved = fibonacciRepository.find();
        return new FibonacciResponseDTO(saved.getCount(), saved.getSequence());
    }

    // Hàm đệ quy tìm số Fibonacci thứ n: F(0) = 0, F(1) = 1, F(n) = F(n - 1) + F(n - 2)
    private long findFibonacci(int n, long[] memo) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        // Nếu vị trí n đã được tính trước đó thì lấy ra dùng luôn
        if (memo[n] != Constants.UNCOMPUTED) {
            return memo[n];
        }
        // Tính đệ quy rồi lưu vào mảng memo để dùng lại
        memo[n] = findFibonacci(n - 1, memo) + findFibonacci(n - 2, memo);
        return memo[n];
    }
}
