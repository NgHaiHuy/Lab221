package repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import model.Person;

// Lớp Repository chịu trách nhiệm lưu trữ danh sách Person trong bộ nhớ (SRP & LSP)
public class PersonRepository implements IPersonRepository {

    // Danh sách lưu trữ các Person đã nhập
    private final List<Person> persons;

    // Constructor khởi tạo danh sách rỗng
    public PersonRepository() {
        this.persons = new ArrayList<>();
    }

    // Xóa toàn bộ danh sách Person hiện tại
    @Override
    public void clear() {
        persons.clear();
    }

    // Thêm một Person vào danh sách lưu trữ
    @Override
    public void save(Person person) {
        if (person != null) {
            persons.add(person);
        }
    }

    // Lưu đè toàn bộ mảng Person vào danh sách lưu trữ
    @Override
    public void saveAll(Person[] personArray) {
        persons.clear();
        if (personArray != null) {
            persons.addAll(Arrays.asList(personArray));
        }
    }

    // Lấy toàn bộ danh sách Person dưới dạng mảng Person[]
    @Override
    public Person[] findAll() {
        return persons.toArray(new Person[0]);
    }

    // Kiểm tra danh sách Person có đang rỗng hay không
    @Override
    public boolean isEmpty() {
        return persons.isEmpty();
    }
}
