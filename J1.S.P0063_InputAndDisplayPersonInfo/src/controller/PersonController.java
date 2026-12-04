package controller;

import constants.Constants;
import constants.Message;
import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import java.util.Scanner;
import service.IPersonService;
import view.IPersonView;

// Lớp Controller chỉ nhận input thô từ người dùng (Scanner) và điều phối giữa Service với View (không gọi Validation)
public class PersonController {

    // Scanner chỉ được dùng trong Controller để nhận dữ liệu từ người dùng
    private final Scanner sc;
    // Phụ thuộc vào interface thay vì lớp cụ thể (Dependency Inversion)
    private final IPersonService personService;
    private final IPersonView personView;

    // Tiêm IPersonService và IPersonView qua constructor (Constructor Injection)
    public PersonController(IPersonService personService, IPersonView personView) {
        this.sc = new Scanner(System.in);
        this.personService = personService;
        this.personView = personView;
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

    // Đọc chuỗi lựa chọn từ bàn phím và gửi sang Service kiểm tra hợp lệ (1 - 3)
    private int inputMenuChoice() {
        while (true) {
            try {
                personView.displayPrompt(Message.INPUT_CHOICE);
                return personService.validateMenuChoice(sc.nextLine());
            } catch (Exception e) {
                personView.displayMessage(e.getMessage());
            }
        }
    }

    // Chức năng 1: Nhập thông tin cho 3 Person, đóng gói RequestDTO và gửi sang Service lưu vào Repository
    private void handleInputPersons() {
        personService.resetPersons();

        for (int i = 0; i < Constants.MAX_PERSONS; i++) {
            personView.displayMessage(Message.INPUT_PERSON_TITLE);

            String name = inputNonEmptyText(Message.INPUT_NAME);
            String address = inputNonEmptyText(Message.INPUT_ADDRESS);

            // Nếu nhập sai salary thì chỉ bắt nhập lại ô salary giống giao diện mẫu
            while (true) {
                try {
                    personView.displayPrompt(Message.INPUT_SALARY);
                    String sSalary = sc.nextLine();
                    PersonRequestDTO requestDTO = new PersonRequestDTO(name, address, sSalary);
                    personService.addPerson(requestDTO);
                    break;
                } catch (Exception e) {
                    personView.displayMessage(e.getMessage());
                }
            }
        }
    }

    // Chức năng 2: Gọi Service lấy dữ liệu từ Repository, sắp xếp tăng dần theo lương rồi đẩy sang View hiển thị
    private void handleDisplaySortedPersons() {
        try {
            PersonResponseDTO responseDTO = personService.getSortedPersonsResponse();
            personView.setResponseDTO(responseDTO);
            personView.display();
        } catch (Exception e) {
            personView.displayMessage(e.getMessage());
        }
    }

    // Hàm phụ đọc chuỗi thô từ bàn phím và nhờ Service kiểm tra không rỗng
    private String inputNonEmptyText(String prompt) {
        while (true) {
            try {
                personView.displayPrompt(prompt);
                return personService.validateText(sc.nextLine());
            } catch (Exception e) {
                personView.displayMessage(e.getMessage());
            }
        }
    }
}
