package controller;

import constants.Constants;
import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import model.FibonacciModel;
import utils.Validation;
import view.FibonacciView;

public class FibonacciController {

    private FibonacciModel fibonacciModel;
    private FibonacciView fibonacciView;

    public FibonacciController() {
        fibonacciModel = new FibonacciModel();
        fibonacciView = new FibonacciView();
    }

    // Receive Request -> Request Data from Model -> Send Data to View
    public void run() {
        try {
            int count = Validation.validatePositiveInteger(Constants.FIBONACCI_COUNT);
            FibonacciRequestDTO requestDTO = new FibonacciRequestDTO(count);

            FibonacciResponseDTO responseDTO = fibonacciModel.generateFibonacci(requestDTO);
            if (responseDTO == null || responseDTO.getSequence() == null || responseDTO.getSequence().isEmpty()) {
                throw new Exception(Message.EMPTY_SEQUENCE);
            }

            fibonacciView.setResponseDTO(responseDTO);
            fibonacciView.display();
        } catch (Exception e) {
            fibonacciView.displayMessage(e.getMessage());
        }
    }
}
