package view;

import constants.Message;
import dto.FibonacciResponseDTO;

public class FibonacciView {

    private FibonacciResponseDTO responseDTO;

    public void setResponseDTO(FibonacciResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    public void display() {
        System.out.println(String.format(Message.TITLE_FIBONACCI, responseDTO.getCount()));
        System.out.println(responseDTO);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
