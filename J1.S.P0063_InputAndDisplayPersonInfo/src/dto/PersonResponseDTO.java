package dto;

import constants.Constants;
import model.Person;

// Đối tượng đóng gói danh sách kết quả trả về từ Service sang Controller và View
public class PersonResponseDTO {

    // Mảng Person sau khi đã sắp xếp tăng dần theo lương
    private Person[] persons;

    // Constructor không tham số
    public PersonResponseDTO() {
    }

    // Constructor có tham số
    public PersonResponseDTO(Person[] persons) {
        this.persons = persons;
    }

    // Getter và Setter
    public Person[] getPersons() {
        return persons;
    }

    public void setPersons(Person[] persons) {
        this.persons = persons;
    }

    // Ghép thông tin tất cả các Person thành chuỗi hiển thị
    @Override
    public String toString() {
        if (persons == null) {
            return Constants.EMPTY_STRING;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < persons.length; i++) {
            if (persons[i] != null) {
                sb.append(persons[i]);
                if (i < persons.length - 1) {
                    sb.append(Constants.NEW_LINE).append(Constants.NEW_LINE);
                }
            }
        }
        return sb.toString();
    }
}
