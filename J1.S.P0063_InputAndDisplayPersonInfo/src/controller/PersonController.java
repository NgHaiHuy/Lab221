package controller;

import dto.PersonRequestDTO;
import dto.PersonResponseDTO;
import service.IPersonService;
import view.IPersonView;

// Lớp Controller chỉ điều phối dữ liệu giữa Service và View (không dùng Scanner, không gọi Validation)
public class PersonController {

    // Phụ thuộc vào interface thay vì lớp cụ thể (Dependency Inversion)
    private final IPersonService personService;
    private final IPersonView personView;

    // Tiêm IPersonService và IPersonView qua constructor (Constructor Injection)
    public PersonController(IPersonService personService, IPersonView personView) {
        this.personService = personService;
        this.personView = personView;
    }

    // Xóa danh sách cũ trước khi nhập đợt 3 Person mới
    public void resetPersons() {
        personService.resetPersons();
    }

    // Nhận RequestDTO từ Main và gửi sang Service để validate lần 2 rồi lưu vào Repository
    public void addPerson(PersonRequestDTO requestDTO) throws Exception {
        personService.addPerson(requestDTO);
    }

    // Gọi Service lấy dữ liệu từ Repository, sắp xếp tăng dần theo lương rồi đẩy sang View hiển thị
    public void displaySortedPersons() throws Exception {
        PersonResponseDTO responseDTO = personService.getSortedPersonsResponse();
        personView.setResponseDTO(responseDTO);
        personView.display();
    }
}
