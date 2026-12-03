package view;

import constants.Message;
import dto.PersonResponseDTO;
import model.Person;

// Lớp View chỉ chịu trách nhiệm hiển thị menu, thông báo và thông tin Person ra console (SRP & LSP)
public class PersonView implements IPersonView {

    // Dữ liệu kết quả nhận từ Controller
    private PersonResponseDTO responseDTO;

    // Gán dữ liệu kết quả để chuẩn bị hiển thị
    @Override
    public void setResponseDTO(PersonResponseDTO responseDTO) {
        this.responseDTO = responseDTO;
    }

    // In menu 3 lựa chọn theo yêu cầu đề bài
    @Override
    public void displayMenu() {
        System.out.println(Message.PROGRAM_HEADER);
        System.out.println(Message.MENU_OPTION_1);
        System.out.println(Message.MENU_OPTION_2);
        System.out.println(Message.MENU_OPTION_3);
    }

    // In thông báo xuống dòng (tiêu đề, thông báo lỗi...)
    @Override
    public void displayMessage(String message) {
        System.out.println(message);
    }

    // In lời nhắc nhập không xuống dòng
    @Override
    public void displayPrompt(String prompt) {
        System.out.print(prompt);
    }

    // Hàm hiển thị thông tin 1 Person theo đúng chữ ký đề bài
    @Override
    public void displayPersonInfo(Person person) {
        System.out.println(person);
        System.out.println();
    }

    // Hiển thị toàn bộ danh sách Person trong ResponseDTO
    @Override
    public void display() {
        if (responseDTO == null || responseDTO.getPersons() == null) {
            return;
        }
        for (Person person : responseDTO.getPersons()) {
            displayPersonInfo(person);
        }
    }
}
