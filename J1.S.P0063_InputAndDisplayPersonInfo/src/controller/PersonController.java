package controller;

import constants.Constants;
import constants.Message;
import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import java.util.Scanner;
import model.Person;
import model.PersonModel;
import utils.Validation;
import view.PersonView;

// Lớp Controller nhận input từ người dùng (Scanner) và điều phối giữa Model với View
public class PersonController {

    // Scanner chỉ được dùng trong Controller để nhận dữ liệu từ người dùng
    private Scanner sc;
    private PersonModel personModel;
    private PersonView personView;

    // Constructor khởi tạo Scanner, Model và View
    public PersonController() {
        sc = new Scanner(System.in);
        personModel = new PersonModel();
        personView = new PersonView();
    }

    // Luồng chính hiển thị Menu 3 lựa chọn
    public void run() {
        while (true) {
            personView.displayMenu();
            int choice = inputMenuChoice();

            switch (choice) {
                case Constants.CHOICE_INPUT:
                    handleInputPersons();
                    break;
                case Constants.CHOICE_DISPLAY:
                    handleDisplaySortedPersons();
                    break;
                case Constants.CHOICE_EXIT:
                    personView.displayMessage(Message.EXIT_MESSAGE);
                    return;
            }
        }
    }

    // Đọc và kiểm tra lựa chọn menu (1 - 3)
    private int inputMenuChoice() {
        while (true) {
            try {
                personView.displayPrompt(Message.INPUT_CHOICE);
                return Validation.getChoice(sc.nextLine(), Constants.MIN_CHOICE, Constants.MAX_CHOICE);
            } catch (Exception e) {
                personView.displayMessage(e.getMessage());
            }
        }
    }

    // Chức năng 1: Nhập thông tin cho 3 Person và lưu vào Model
    private void handleInputPersons() {
        Person[] persons = new Person[Constants.MAX_PERSONS];

        for (int i = 0; i < persons.length; i++) {
            personView.displayMessage(Message.INPUT_PERSON_TITLE);

            String name = inputNonEmptyText(Message.INPUT_NAME);
            String address = inputNonEmptyText(Message.INPUT_ADDRESS);

            // Nếu nhập sai salary thì chỉ bắt nhập lại ô salary giống giao diện mẫu
            while (true) {
                try {
                    personView.displayPrompt(Message.INPUT_SALARY);
                    String sSalary = sc.nextLine();
                    PersonRequestDTO requestDTO = new PersonRequestDTO(name, address, sSalary);
                    persons[i] = personModel.inputPersonInfo(requestDTO);
                    break;
                } catch (Exception e) {
                    personView.displayMessage(e.getMessage());
                }
            }
        }

        personModel.setPersons(persons);
    }

    // Chức năng 2: Gọi Model sắp xếp tăng dần theo lương rồi đẩy sang View hiển thị
    private void handleDisplaySortedPersons() {
        try {
            PersonResponseDTO responseDTO = personModel.getSortedPersonsResponse();
            personView.setResponseDTO(responseDTO);
            personView.display();
        } catch (Exception e) {
            personView.displayMessage(e.getMessage());
        }
    }

    // Hàm phụ đọc chuỗi không rỗng (dùng cho name và address)
    private String inputNonEmptyText(String prompt) {
        while (true) {
            try {
                personView.displayPrompt(prompt);
                return Validation.getString(sc.nextLine());
            } catch (Exception e) {
                personView.displayMessage(e.getMessage());
            }
        }
    }
}
