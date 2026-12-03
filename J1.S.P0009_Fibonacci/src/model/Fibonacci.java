package model;

import constants.Constants;
import constants.Message;
import java.util.List;

// Lớp thực thể (Entity) biểu diễn dãy số Fibonacci
public class Fibonacci {

    // Số lượng phần tử của dãy
    private int count;
    // Danh sách các số Fibonacci
    private List<Long> sequence;

    // Constructor không tham số
    public Fibonacci() {
    }

    // Constructor có tham số
    public Fibonacci(int count, List<Long> sequence) {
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
