package main;

import constants.Constants;
import constants.Message;
import controller.PersonController;
import dto.PersonRequestDTO;
import java.util.Scanner;
import repository.IPersonRepository;
import repository.PersonRepository;
import service.IPersonService;
import service.PersonService;
import utils.Validation;
import view.IPersonView;
import view.PersonView;

// Điểm bắt đầu chương trình: wiring dependency, nhận input bằng Scanner, validate lần 1 và gọi Controller
public class Main {

    public static void main(String[] args) {
        // Khởi tạo Repository, Service, View và tiêm phụ thuộc vào Controller
        IPersonRepository repository = new PersonRepository();
        IPersonService service = new PersonService(repository);
        IPersonView view = new PersonView();
        PersonController controller = new PersonController(service, view);

        // Scanner chỉ được khởi tạo và sử dụng trong Main
        Scanner sc = new Scanner(System.in);

        while (true) {
            displayMenu();
            int choice = inputMenuChoice(sc);

            switch (choice) {
                case Constants.CHOICE_INPUT:
                    handleInputPersons(sc, controller);
                    break;
                case Constants.CHOICE_DISPLAY:
                    try {
                        controller.displaySortedPersons();
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case Constants.CHOICE_EXIT:
                    System.out.println(Message.EXIT_MESSAGE);
                    return;
            }
        }
    }

    // Hiển thị menu 3 lựa chọn
    private static void displayMenu() {
        System.out.println(Message.PROGRAM_HEADER);
        System.out.println(Message.MENU_OPTION_1);
        System.out.println(Message.MENU_OPTION_2);
        System.out.println(Message.MENU_OPTION_3);
    }

    // Đọc và validate lần 1 lựa chọn menu (1 - 3) qua utils.Validation
    private static int inputMenuChoice(Scanner sc) {
        while (true) {
            try {
                System.out.print(Message.INPUT_CHOICE);
                return Validation.getChoice(sc.nextLine(), Constants.MIN_CHOICE, Constants.MAX_CHOICE);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Chức năng 1: Nhập thông tin cho 3 Person, validate lần 1 tại Main rồi gửi RequestDTO sang Controller
    private static void handleInputPersons(Scanner sc, PersonController controller) {
        controller.resetPersons();

        for (int i = 0; i < Constants.MAX_PERSONS; i++) {
            System.out.println(Message.INPUT_PERSON_TITLE);

            String name = inputNonEmptyText(sc, Message.INPUT_NAME);
            String address = inputNonEmptyText(sc, Message.INPUT_ADDRESS);

            // Nếu nhập sai salary thì chỉ bắt nhập lại ô salary giống giao diện mẫu
            while (true) {
                try {
                    System.out.print(Message.INPUT_SALARY);
                    String sSalary = sc.nextLine();
                    // Validate lần 1 ngay tại Main qua utils.Validation
                    Validation.validateSalary(sSalary);

                    PersonRequestDTO requestDTO = new PersonRequestDTO(name, address, sSalary);
                    controller.addPerson(requestDTO);
                    break;
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }

    // Hàm phụ đọc và validate lần 1 chuỗi không rỗng (dùng cho name và address)
    private static String inputNonEmptyText(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Validation.getString(sc.nextLine());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
