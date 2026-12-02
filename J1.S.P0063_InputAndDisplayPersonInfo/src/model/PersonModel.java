package model;

import constants.Message;
import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import utils.Validation;

// Lớp Model lưu trữ mảng Person và xử lý logic validate, sắp xếp BubbleSort
public class PersonModel {

    // Mảng lưu danh sách các Person đã nhập
    private Person[] persons;

    // Constructor không tham số
    public PersonModel() {
    }

    // Getter và Setter
    public Person[] getPersons() {
        return persons;
    }

    public void setPersons(Person[] persons) {
        this.persons = persons;
    }

    // Hàm tạo đối tượng Person theo đúng chữ ký đề bài, tự kiểm tra và ném Exception nếu salary lỗi
    public Person inputPersonInfo(String name, String address, String sSalary) throws Exception {
        double salary = Validation.validateSalary(sSalary);
        return new Person(name, address, salary);
    }

    // Quá tải nhận trực tiếp RequestDTO từ Controller
    public Person inputPersonInfo(PersonRequestDTO requestDTO) throws Exception {
        return inputPersonInfo(requestDTO.getName(), requestDTO.getAddress(), requestDTO.getSSalary());
    }

    // Sắp xếp mảng Person tăng dần theo salary bằng thuật toán BubbleSort
    public Person[] sortBySalary(Person[] person) throws Exception {
        if (person == null || person.length == 0) {
            throw new Exception(Message.EMPTY_PERSON_LIST);
        }
        int n = person.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (person[j] == null || person[j + 1] == null) {
                    throw new Exception(Message.EMPTY_PERSON_LIST);
                }
                // Đổi chỗ nếu lương người đứng trước lớn hơn người đứng sau
                if (person[j].getSalary() > person[j + 1].getSalary()) {
                    Person temp = person[j];
                    person[j] = person[j + 1];
                    person[j + 1] = temp;
                }
            }
        }
        return person;
    }

    // Sắp xếp danh sách hiện tại và đóng gói vào ResponseDTO trả về cho Controller/View
    public PersonResponseDTO getSortedPersonsResponse() throws Exception {
        this.persons = sortBySalary(this.persons);
        return new PersonResponseDTO(this.persons);
    }
}
