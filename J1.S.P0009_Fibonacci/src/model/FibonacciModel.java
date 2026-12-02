package model;

import constants.Constants;
import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FibonacciModel {

    private int count;
    private List<Long> sequence;

    public FibonacciModel() {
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

    // Process Request Data from Controller and return Response Data
    public FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO) {
        this.count = requestDTO.getCount();
        long[] memo = new long[this.count];
        Arrays.fill(memo, Constants.UNCOMPUTED);

        this.sequence = new ArrayList<>();
        for (int i = 0; i < this.count; i++) {
            this.sequence.add(findFibonacci(i, memo));
        }

        return new FibonacciResponseDTO(this.count, this.sequence);
    }

    // Recursive definition: F(0) = 0, F(1) = 1, F(n) = F(n - 1) + F(n - 2)
    private long findFibonacci(int n, long[] memo) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        if (memo[n] != Constants.UNCOMPUTED) {
            return memo[n];
        }
        memo[n] = findFibonacci(n - 1, memo) + findFibonacci(n - 2, memo);
        return memo[n];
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
