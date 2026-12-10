package controller;

import constants.Message;
import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import java.util.List;
import service.ITaskService;
import view.ITaskView;

// Lớp Controller chỉ điều phối dữ liệu giữa Service và View (không dùng Scanner, không gọi Validation, không System.out)
public class TaskController {

    // Phụ thuộc vào interface thay vì lớp cụ thể (Dependency Inversion)
    private final ITaskService taskService;
    private final ITaskView taskView;

    // Tiêm ITaskService và ITaskView qua constructor (Constructor Injection)
    public TaskController(ITaskService taskService, ITaskView taskView) {
        this.taskService = taskService;
        this.taskView = taskView;
    }

    // Chức năng 1: Nhận RequestDTO từ Main -> gọi Service thêm vào Repository -> thông báo qua View
    public void addTask(TaskRequestDTO requestDTO) throws Exception {
        int createdId = taskService.addTask(requestDTO);
        taskView.displayMessage(String.format(Message.ADD_SUCCESS, createdId));
    }

    // Chức năng 2: Nhận RequestDTO chứa ID -> gọi Service xóa trong Repository -> thông báo qua View
    public void deleteTask(TaskRequestDTO requestDTO) throws Exception {
        taskService.deleteTask(requestDTO);
        taskView.displayMessage(Message.DELETE_SUCCESS);
    }

    // Chức năng 3: Gọi Service lấy danh sách Task đã sắp xếp và tính Time -> đẩy sang View hiển thị
    public void displayTasks() throws Exception {
        List<TaskResponseDTO> taskList = taskService.getDisplayTasks();
        taskView.setTaskList(taskList);
        taskView.display();
    }

    // Kiểm tra danh sách Task hiện tại có đang rỗng hay không
    public boolean isTaskListEmpty() {
        return taskService.isEmpty();
    }
}
