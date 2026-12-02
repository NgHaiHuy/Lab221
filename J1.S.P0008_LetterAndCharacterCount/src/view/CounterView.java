package view;

import dto.CounterResponseDTO;

public class CounterView {

    private CounterResponseDTO responseDTO;

    public void setResponseDTO(CounterResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    public void display() {
        System.out.println(responseDTO);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
