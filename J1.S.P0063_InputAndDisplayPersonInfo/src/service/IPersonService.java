package service;

import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import model.Person;

// Interface quy định các nghiệp vụ validate lần 2, lưu trữ và sắp xếp Person (DIP & OCP)
public interface IPersonService {

    // Làm mới danh sách lưu trữ trong Repository trước khi nhập đợt mới
    void resetPersons();

    // Tạo đối tượng Person theo đúng chữ ký đề bài, tự kiểm tra dữ liệu hợp lệ qua Validation
    Person inputPersonInfo(String name, String address, String sSalary) throws Exception;

    // Validate lần 2 RequestDTO và lưu Person vào Repository
    void addPerson(PersonRequestDTO requestDTO) throws Exception;

    // Sắp xếp mảng Person tăng dần theo salary bằng BubbleSort
    Person[] sortBySalary(Person[] person) throws Exception;

    // Lấy danh sách Person từ Repository, sắp xếp theo lương và trả về ResponseDTO
    PersonResponseDTO getSortedPersonsResponse() throws Exception;
}
