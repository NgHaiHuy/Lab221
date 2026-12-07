package service;

import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import model.Person;

// Interface quy định các nghiệp vụ lưu trữ và sắp xếp Person (DIP & OCP)
public interface IPersonService {

    // Làm mới danh sách lưu trữ trong Repository trước khi nhập đợt mới
    void resetPersons();

    // Tạo đối tượng Person theo đúng chữ ký đề bài
    Person inputPersonInfo(String name, String address, String sSalary);

    // Lưu Person từ RequestDTO vào Repository
    void addPerson(PersonRequestDTO requestDTO);

    // Sắp xếp mảng Person tăng dần theo salary bằng BubbleSort
    Person[] sortBySalary(Person[] person) throws Exception;

    // Lấy danh sách Person từ Repository, sắp xếp theo lương và trả về ResponseDTO
    PersonResponseDTO getSortedPersonsResponse() throws Exception;
}
