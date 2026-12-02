package service;

import constants.Constants;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Fibonacci;

public class FibonacciService {

    public FibonacciService() {
    }

    // Generate Fibonacci sequence using recursion with memoization
    public FibonacciResponseDTO generateFibonacci(FibonacciRequestDTO requestDTO) {
        int count = requestDTO.getCount();
        long[] memo = new long[count];
        Arrays.fill(memo, Constants.UNCOMPUTED);

        List<Long> sequence = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            sequence.add(findFibonacci(i, memo));
        }

        Fibonacci fibonacci = new Fibonacci(count, sequence);
        return new FibonacciResponseDTO(fibonacci.getCount(), fibonacci.getSequence());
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
}
