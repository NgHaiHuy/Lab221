package controller;

import constants.Message;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.Scanner;
import model.CounterModel;
import utils.Validation;
import view.CounterView;

public class CounterController {

    private Scanner sc;
    private CounterModel counterModel;
    private CounterView counterView;

    public CounterController() {
        sc = new Scanner(System.in);
        counterModel = new CounterModel();
        counterView = new CounterView();
    }

    // Receive User Request (input ONLY in Controller) -> Model -> View
    public void run() {
        while (true) {
            try {
                counterView.displayMessage(Message.INPUT_CONTENT);
                String content = Validation.getString(sc.nextLine());

                CounterRequestDTO requestDTO = new CounterRequestDTO(content);
                CounterResponseDTO responseDTO = counterModel.countLettersAndCharacters(requestDTO);
                if (responseDTO == null) {
                    throw new Exception(Message.EMPTY_RESULT);
                }

                counterView.setResponseDTO(responseDTO);
                counterView.display();
                break;
            } catch (Exception e) {
                counterView.displayMessage(e.getMessage());
            }
        }
    }
}
