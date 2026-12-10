package controller;

import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import service.IPersonService;

// Lớp Controller chỉ điều phối gọi Service và trả kết quả về Main (không Scanner, không Validation, không View/System.out)
public class PersonController {

    // Phụ thuộc vào interface IPersonService thay vì lớp cụ thể (Dependency Inversion)
    private final IPersonService personService;

    // Tiêm IPersonService qua constructor (Constructor Injection)
    public PersonController(IPersonService personService) {
        this.personService = personService;
    }

    // Xóa danh sách cũ trước khi nhập đợt 3 Person mới
    public void resetPersons() {
        personService.resetPersons();
    }

    // Nhận RequestDTO từ Main và gửi sang Service để lưu vào Repository
    public void addPerson(PersonRequestDTO requestDTO) {
        personService.addPerson(requestDTO);
    }

    // Gọi Service lấy dữ liệu từ Repository, sắp xếp tăng dần theo lương rồi trả ResponseDTO về Main
    public PersonResponseDTO getSortedPersons() throws Exception {
        return personService.getSortedPersonsResponse();
    }
}
