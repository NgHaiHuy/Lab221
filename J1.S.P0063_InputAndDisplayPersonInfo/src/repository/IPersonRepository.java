package repository;

import model.Person;

// Interface quy định các thao tác lưu trữ và truy xuất danh sách Person (DIP & ISP)
public interface IPersonRepository {

    // Xóa toàn bộ danh sách Person hiện tại để nhập đợt mới
    void clear();

    // Lưu thêm một Person vào kho dữ liệu
    void save(Person person);

    // Lưu đè toàn bộ mảng Person vào kho dữ liệu
    void saveAll(Person[] persons);

    // Lấy toàn bộ mảng Person đang lưu
    Person[] findAll();

    // Kiểm tra kho dữ liệu có đang rỗng hay không
    boolean isEmpty();
}
