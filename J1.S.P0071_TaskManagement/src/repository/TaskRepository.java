package repository;

import constants.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import model.Task;

// Lớp Repository chịu trách nhiệm lưu trữ và CRUD danh sách Task trong bộ nhớ (SRP & LSP)
public class TaskRepository implements ITaskRepository {

    // Danh sách lưu trữ các Task
    private final List<Task> tasks;
    // Bộ đếm ID tăng dần liên tục, không bao giờ cấp lại ID đã xóa
    private int lastId;

    // Constructor khởi tạo danh sách rỗng và bộ đếm ID ban đầu
    public TaskRepository() {
        this.tasks = new ArrayList<>();
        this.lastId = Constants.INITIAL_LAST_ID;
    }

    // Lưu thêm một Task vào danh sách và cập nhật ID lớn nhất đã cấp
    @Override
    public void save(Task task) {
        if (task != null) {
            tasks.add(task);
            if (task.getId() > lastId) {
                lastId = task.getId();
            }
        }
    }

    // Trả về bản sao danh sách Task đang lưu
    @Override
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    // Tìm Task theo ID
    @Override
    public Task findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    // Xóa Task theo ID nếu tồn tại trong danh sách
    @Override
    public boolean deleteById(int id) {
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    // Lấy ID gần nhất đã cấp (không giảm khi xóa để tránh cấp trùng ID cũ)
    @Override
    public int getLastId() {
        return lastId;
    }

    // Kiểm tra danh sách Task có đang rỗng hay không
    @Override
    public boolean isEmpty() {
        return tasks.isEmpty();
    }
}
