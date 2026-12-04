package service;

import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import model.Person;

// Interface quy định các nghiệp vụ validate, lưu trữ và sắp xếp Person (DIP & OCP)
public interface IPersonService {

    // Kiểm tra lựa chọn menu hợp lệ ngay tại Service
    int validateMenuChoice(String rawChoice) throws Exception;

    // Kiểm tra chuỗi văn bản không rỗng ngay tại Service
    String validateText(String rawText) throws Exception;

    // Làm mới danh sách lưu trữ trong Repository trước khi nhập đợt mới
    void resetPersons();

    // Tạo đối tượng Person theo đúng chữ ký đề bài, tự kiểm tra dữ liệu hợp lệ
    Person inputPersonInfo(String name, String address, String sSalary) throws Exception;

    // Validate RequestDTO và lưu Person vào Repository
    void addPerson(PersonRequestDTO requestDTO) throws Exception;

    // Sắp xếp mảng Person tăng dần theo salary bằng BubbleSort
    Person[] sortBySalary(Person[] person) throws Exception;

    // Lấy danh sách Person từ Repository, sắp xếp theo lương và trả về ResponseDTO
    PersonResponseDTO getSortedPersonsResponse() throws Exception;
}
