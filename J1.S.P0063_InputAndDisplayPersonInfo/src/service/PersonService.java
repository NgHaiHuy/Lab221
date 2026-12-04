package service;

import constants.Constants;
import constants.Message;
import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import model.Person;
import repository.IPersonRepository;
import utils.Validation;

// Lớp Service thực hiện toàn bộ validate, lưu dữ liệu vào Repository và lấy từ Repository ra để sắp xếp (SRP, OCP, DIP)
public class PersonService implements IPersonService {

    // Phụ thuộc vào interface IPersonRepository thay vì lớp cụ thể (DIP)
    private final IPersonRepository personRepository;

    // Tiêm IPersonRepository qua constructor (Constructor Injection)
    public PersonService(IPersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // Kiểm tra lựa chọn menu nằm trong khoảng cho phép
    @Override
    public int validateMenuChoice(String rawChoice) throws Exception {
        return Validation.getChoice(rawChoice, Constants.MIN_CHOICE, Constants.MAX_CHOICE);
    }

    // Kiểm tra chuỗi nhập vào không được rỗng
    @Override
    public String validateText(String rawText) throws Exception {
        return Validation.getString(rawText);
    }

    // Xóa dữ liệu cũ trong Repository trước khi nhập danh sách Person mới
    @Override
    public void resetPersons() {
        personRepository.clear();
    }

    // Hàm tạo đối tượng Person theo đúng chữ ký đề bài, tự kiểm tra và ném Exception nếu dữ liệu lỗi
    @Override
    public Person inputPersonInfo(String name, String address, String sSalary) throws Exception {
        String validName = Validation.getString(name);
        String validAddress = Validation.getString(address);
        double salary = Validation.validateSalary(sSalary);
        return new Person(validName, validAddress, salary);
    }

    // Validate dữ liệu từ RequestDTO rồi lưu trực tiếp vào Repository
    @Override
    public void addPerson(PersonRequestDTO requestDTO) throws Exception {
        if (requestDTO == null) {
            throw new Exception(Message.EMPTY_INPUT);
        }
        Person person = inputPersonInfo(requestDTO.getName(), requestDTO.getAddress(), requestDTO.getSSalary());
        personRepository.save(person);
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

    // Lấy dữ liệu từ Repository, sắp xếp tăng dần theo lương, cập nhật lại Repository và trả về ResponseDTO
    @Override
    public PersonResponseDTO getSortedPersonsResponse() throws Exception {
        if (personRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_PERSON_LIST);
        }
        Person[] storedPersons = personRepository.findAll();
        Person[] sortedPersons = sortBySalary(storedPersons);
        personRepository.saveAll(sortedPersons);
        return new PersonResponseDTO(sortedPersons);
    }
}
