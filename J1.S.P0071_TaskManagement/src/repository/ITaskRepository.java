package repository;

import java.util.List;
import model.Task;

// Interface quy định các thao tác lưu trữ và truy xuất danh sách Task (DIP & ISP)
public interface ITaskRepository {

    // Lưu thêm một Task mới vào kho dữ liệu
    void save(Task task);

    // Lấy toàn bộ danh sách Task đang lưu
    List<Task> findAll();

    // Tìm một Task theo ID
    Task findById(int id);

    // Xóa một Task theo ID (trả về true nếu xóa thành công)
    boolean deleteById(int id);

    // Lấy ID của Task cuối cùng trong danh sách (0 nếu danh sách rỗng)
    int getLastId();

    // Kiểm tra kho dữ liệu có đang rỗng hay không
    boolean isEmpty();
}
