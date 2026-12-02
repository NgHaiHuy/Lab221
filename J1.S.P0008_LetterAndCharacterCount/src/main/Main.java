package main;

import constants.Message;
import controller.CounterController;
import dto.CounterRequestDTO;
import java.util.Scanner;
import utils.Validation;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CounterController controller = new CounterController();

        while (true) {
            try {
                System.out.println(Message.INPUT_CONTENT);
                CounterRequestDTO requestDTO = new CounterRequestDTO();
                requestDTO.setContent(Validation.getString(sc.nextLine()));

                controller.countText(requestDTO);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
