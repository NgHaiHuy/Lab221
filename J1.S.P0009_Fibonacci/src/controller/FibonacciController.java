package controller;

import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import service.FibonacciService;
import view.FibonacciView;

public class FibonacciController {

    private FibonacciService fibonacciService;
    private FibonacciView fibonacciView;

    public FibonacciController() {
        fibonacciService = new FibonacciService();
        fibonacciView = new FibonacciView();
    }

    // Function: Find and display Fibonacci sequence
    public void displayFibonacci(FibonacciRequestDTO requestDTO) throws Exception {
        if (requestDTO == null || requestDTO.getCount() <= 0) {
            throw new Exception(Message.POSITIVE_NUMBER);
        }

        FibonacciResponseDTO result = fibonacciService.generateFibonacci(requestDTO);
        if (result == null || result.getSequence() == null || result.getSequence().isEmpty()) {
            throw new Exception(Message.EMPTY_SEQUENCE);
        }

        fibonacciView.setResponseDTO(result);
        fibonacciView.display();
    }
}
