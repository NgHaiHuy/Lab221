package controller;

import constants.Message;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import service.CounterService;
import view.CounterView;

public class CounterController {

    private CounterService counterService;
    private CounterView counterView;

    public CounterController() {
        counterService = new CounterService();
        counterView = new CounterView();
    }

    // Function: Count letters and characters then display result
    public void countText(CounterRequestDTO requestDTO) throws Exception {
        if (requestDTO == null || requestDTO.getContent() == null || requestDTO.getContent().isEmpty()) {
            throw new Exception(Message.EMPTY_INPUT);
        }

        CounterResponseDTO result = counterService.countLettersAndCharacters(requestDTO);
        if (result == null) {
            throw new Exception(Message.EMPTY_RESULT);
        }

        counterView.setResponseDTO(result);
        counterView.display();
    }
}
