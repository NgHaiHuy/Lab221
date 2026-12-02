package dto;

import constants.Constants;
import constants.Message;
import java.util.List;

public class FibonacciResponseDTO {

    private int count;
    private List<Long> sequence;

    public FibonacciResponseDTO() {
    }

    public FibonacciResponseDTO(int count, List<Long> sequence) {
        this.count = count;
        this.sequence = sequence;
    }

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
