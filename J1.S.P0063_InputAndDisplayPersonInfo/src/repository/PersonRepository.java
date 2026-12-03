package repository;

import model.Person;

// Lớp Repository chịu trách nhiệm lưu trữ mảng Person trong bộ nhớ (SRP & LSP)
public class PersonRepository implements IPersonRepository {

    // Mảng lưu danh sách các Person đã nhập
    private Person[] persons;

    // Constructor không tham số
    public PersonRepository() {
    }

    // Lưu toàn bộ mảng Person vào bộ nhớ
    @Override
    public void saveAll(Person[] persons) {
        this.persons = persons;
    }

    // Lấy toàn bộ mảng Person đang lưu
    @Override
    public Person[] findAll() {
        return persons;
    }

    // Kiểm tra mảng Person có đang rỗng hay chưa có dữ liệu không
    @Override
    public boolean isEmpty() {
        return persons == null || persons.length == 0;
    }
}
