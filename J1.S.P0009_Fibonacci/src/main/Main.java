package main;

import constants.Constants;
import controller.FibonacciController;
import dto.FibonacciRequestDTO;
import utils.Validation;

public class Main {

    public static void main(String[] args) {
        FibonacciController controller = new FibonacciController();
        try {
            FibonacciRequestDTO requestDTO = new FibonacciRequestDTO();
            requestDTO.setCount(Validation.validatePositiveInteger(Constants.FIBONACCI_COUNT));
            controller.displayFibonacci(requestDTO);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
