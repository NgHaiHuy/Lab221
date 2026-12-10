package controller;

import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import java.util.List;
import service.ITaskService;

// Lớp Controller chỉ điều phối gọi Service và trả kết quả về Main (không Scanner, không Validation, không View/System.out)
public class TaskController {

    // Phụ thuộc vào interface ITaskService thay vì lớp cụ thể (Dependency Inversion)
    private final ITaskService taskService;

    // Tiêm ITaskService qua constructor (Constructor Injection)
    public TaskController(ITaskService taskService) {
        this.taskService = taskService;
    }

    // Chức năng 1: Nhận RequestDTO từ Main -> gọi Service thêm vào Repository -> trả về ID vừa tạo
    public int addTask(TaskRequestDTO requestDTO) throws Exception {
        return taskService.addTask(requestDTO);
    }

    // Chức năng 2: Nhận RequestDTO chứa ID -> gọi Service xóa trong Repository
    public void deleteTask(TaskRequestDTO requestDTO) throws Exception {
        taskService.deleteTask(requestDTO);
    }

    // Chức năng 3: Gọi Service lấy danh sách Task đã sắp xếp và tính Time -> trả về cho Main hiển thị
    public List<TaskResponseDTO> getDisplayTasks() throws Exception {
        return taskService.getDisplayTasks();
    }

    // Kiểm tra danh sách Task hiện tại có đang rỗng hay không
    public boolean isTaskListEmpty() {
        return taskService.isEmpty();
    }
}
