package dto;

import constants.Constants;
import constants.Message;
import java.util.List;

// Đối tượng đóng gói dữ liệu kết quả trả về từ Service sang Controller và View
public class FibonacciResponseDTO {

    // Số lượng phần tử của dãy
    private int count;
    // Danh sách các số Fibonacci đã tính được
    private List<Long> sequence;

    // Constructor không tham số
    public FibonacciResponseDTO() {
    }

    // Constructor có tham số
    public FibonacciResponseDTO(int count, List<Long> sequence) {
        this.count = count;
        this.sequence = sequence;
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

    // Ghép các số Fibonacci thành một chuỗi cách nhau bởi dấu phẩy để View in ra
    @Override
    public String toString() {
        if (sequence == null || sequence.isEmpty()) {
            return Constants.EMPTY_STRING;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sequence.size(); i++) {
            sb.append(sequence.get(i));
            // Thêm dấu ", " giữa các phần tử (trừ phần tử cuối cùng)
            if (i < sequence.size() - 1) {
                sb.append(Message.SEPARATOR);
            }
        }
        return sb.toString();
    }
}
