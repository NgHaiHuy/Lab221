package service;

import constants.Constants;
import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Fibonacci;
import repository.IFibonacciRepository;
import utils.Validation;

// Lớp Service validate yêu cầu, lưu vào Repository rồi lấy từ Repository ra để tính Fibonacci (SRP, OCP, DIP)
public class FibonacciService implements IFibonacciService {

    // Phụ thuộc vào interface IFibonacciRepository thay vì lớp cụ thể (DIP)
    private final IFibonacciRepository fibonacciRepository;

    // Tiêm IFibonacciRepository qua constructor (Constructor Injection)
    public FibonacciService(IFibonacciRepository fibonacciRepository) {
        this.fibonacciRepository = fibonacciRepository;
    }

    // Validate request -> lưu dữ liệu vào Repository -> lấy từ Repository ra tính -> trả về ResponseDTO
    @Override
    public FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO) throws Exception {
        if (requestDTO == null) {
            throw new Exception(Message.POSITIVE_NUMBER);
        }
        // Kiểm tra số lượng phần tử hợp lệ ngay tại Service
        int validCount = Validation.validatePositiveInteger(requestDTO.getCount());

        // Lưu dữ liệu đầu vào từ Request vào Repository trước
        Fibonacci inputData = new Fibonacci();
        inputData.setCount(validCount);
        fibonacciRepository.save(inputData);

        // Lấy dữ liệu từ Repository ra để thực hiện tính toán
        Fibonacci stored = fibonacciRepository.find();
        int count = stored.getCount();

        // Mảng lưu tạm kết quả đã tính giúp hàm đệ quy chạy nhanh hơn
        long[] memo = new long[count];
        Arrays.fill(memo, Constants.UNCOMPUTED);

        List<Long> sequence = new ArrayList<>();
        // Tính lần lượt từng số từ vị trí 0 đến count - 1
        for (int i = 0; i < count; i++) {
            sequence.add(findFibonacci(i, memo));
        }

        // Cập nhật kết quả vào Repository và trả về ResponseDTO
        stored.setSequence(sequence);
        fibonacciRepository.save(stored);

        return new FibonacciResponseDTO(stored.getCount(), stored.getSequence());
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
