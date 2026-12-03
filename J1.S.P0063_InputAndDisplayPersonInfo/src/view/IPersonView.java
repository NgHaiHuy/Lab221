package view;

import dto.PersonResponseDTO;
import model.Person;

// Interface quy định các thao tác hiển thị menu, thông báo và thông tin Person (DIP & ISP)
public interface IPersonView {

    // Gán dữ liệu kết quả để chuẩn bị hiển thị
    void setResponseDTO(PersonResponseDTO responseDTO);

    // Hiển thị menu 3 lựa chọn
    void displayMenu();

    // Hiển thị thông báo xuống dòng
    void displayMessage(String message);

    // Hiển thị lời nhắc nhập không xuống dòng
    void displayPrompt(String prompt);

    // Hiển thị thông tin 1 Person theo đúng chữ ký đề bài
    void displayPersonInfo(Person person);

    // Hiển thị toàn bộ danh sách Person trong ResponseDTO
    void display();
}
