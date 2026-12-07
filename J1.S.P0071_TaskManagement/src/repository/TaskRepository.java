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

    // Constructor khởi tạo danh sách rỗng
    public TaskRepository() {
        this.tasks = new ArrayList<>();
    }

    // Lưu thêm một Task vào danh sách
    @Override
    public void save(Task task) {
        if (task != null) {
            tasks.add(task);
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

    // Lấy ID của Task cuối cùng để tính ID mới = ID last task + 1
    @Override
    public int getLastId() {
        if (tasks.isEmpty()) {
            return Constants.INITIAL_LAST_ID;
        }
        return tasks.get(tasks.size() - 1).getId();
    }

    // Kiểm tra danh sách Task có đang rỗng hay không
    @Override
    public boolean isEmpty() {
        return tasks.isEmpty();
    }
}
