package service;

import constants.Message;
import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import model.Person;
import repository.IPersonRepository;
import utils.Validation;

// Lớp Service chứa toàn bộ logic nghiệp vụ tạo và sắp xếp Person theo lương (SRP, OCP, DIP)
public class PersonService implements IPersonService {

    // Phụ thuộc vào interface IPersonRepository thay vì lớp cụ thể (DIP)
    private final IPersonRepository personRepository;

    // Tiêm IPersonRepository qua constructor (Constructor Injection)
    public PersonService(IPersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // Hàm tạo đối tượng Person theo đúng chữ ký đề bài, tự kiểm tra và ném Exception nếu salary lỗi
    @Override
    public Person inputPersonInfo(String name, String address, String sSalary) throws Exception {
        double salary = Validation.validateSalary(sSalary);
        return new Person(name, address, salary);
    }

    // Quá tải nhận trực tiếp RequestDTO từ Controller
    @Override
    public Person inputPersonInfo(PersonRequestDTO requestDTO) throws Exception {
        return inputPersonInfo(requestDTO.getName(), requestDTO.getAddress(), requestDTO.getSSalary());
    }

    // Lưu mảng Person vào Repository
    @Override
    public void savePersons(Person[] persons) {
        personRepository.saveAll(persons);
    }

    // Sắp xếp mảng Person tăng dần theo salary bằng thuật toán BubbleSort
    @Override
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

    // Lấy dữ liệu từ Repository, sắp xếp tăng dần theo lương và đóng gói vào ResponseDTO
    @Override
    public PersonResponseDTO getSortedPersonsResponse() throws Exception {
        if (personRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_PERSON_LIST);
        }
        Person[] sortedPersons = sortBySalary(personRepository.findAll());
        personRepository.saveAll(sortedPersons);
        return new PersonResponseDTO(sortedPersons);
    }
}
