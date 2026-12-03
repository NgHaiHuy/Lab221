package service;

import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import model.Person;

// Interface quy định các nghiệp vụ xử lý thông tin Person (DIP & OCP)
public interface IPersonService {

    // Tạo đối tượng Person theo đúng chữ ký đề bài, tự kiểm tra salary
    Person inputPersonInfo(String name, String address, String sSalary) throws Exception;

    // Quá tải nhận trực tiếp RequestDTO từ Controller
    Person inputPersonInfo(PersonRequestDTO requestDTO) throws Exception;

    // Lưu danh sách Person đã nhập vào Repository
    void savePersons(Person[] persons);

    // Sắp xếp mảng Person tăng dần theo salary bằng BubbleSort
    Person[] sortBySalary(Person[] person) throws Exception;

    // Lấy danh sách Person đã sắp xếp đóng gói trong ResponseDTO
    PersonResponseDTO getSortedPersonsResponse() throws Exception;
}
