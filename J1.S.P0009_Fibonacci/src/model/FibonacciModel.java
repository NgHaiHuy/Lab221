package model;

import constants.Constants;
import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Lớp Model chứa dữ liệu và xử lý tính toán dãy Fibonacci bằng đệ quy
public class FibonacciModel {

    // Số lượng phần tử cần tạo
    private int count;
    // Danh sách lưu dãy số Fibonacci
    private List<Long> sequence;

    // Constructor không tham số
    public FibonacciModel() {
    }

    // Getter và Setter
    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public List<Long> getSequence() {
        return sequence;
    }

    public void setSequence(List<Long> sequence) {
        this.sequence = sequence;
    }

    // Nhận yêu cầu từ Controller, tính dãy Fibonacci và trả về ResponseDTO
    public FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO) {
        this.count = requestDTO.getCount();
        // Mảng lưu tạm kết quả đã tính giúp hàm đệ quy chạy nhanh hơn
        long[] memo = new long[this.count];
        Arrays.fill(memo, Constants.UNCOMPUTED);

        this.sequence = new ArrayList<>();
        // Tính lần lượt từng số từ vị trí 0 đến count - 1
        for (int i = 0; i < this.count; i++) {
            this.sequence.add(findFibonacci(i, memo));
        }

        return new FibonacciResponseDTO(this.count, this.sequence);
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

    // Chuyển dãy Fibonacci thành chuỗi để hiển thị
    @Override
    public String toString() {
        if (sequence == null || sequence.isEmpty()) {
            return Constants.EMPTY_STRING;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sequence.size(); i++) {
            sb.append(sequence.get(i));
            if (i < sequence.size() - 1) {
                sb.append(Message.SEPARATOR);
            }
        }
        return sb.toString();
    }
}
