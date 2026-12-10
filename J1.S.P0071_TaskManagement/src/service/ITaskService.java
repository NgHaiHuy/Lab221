package service;

import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import java.util.List;
import model.Task;

// Interface quy định các nghiệp vụ thêm, xóa và lấy danh sách Task (DIP & OCP)
public interface ITaskService {

    // Thêm Task mới theo đúng chữ ký đề bài, kiểm tra trùng lịch và trả về ID vừa tạo
    int addTask(String requirementName, String assignee, String reviewer,
            String taskTypeID, String date, String planFrom, String planTo) throws Exception;

    // Thêm Task mới từ RequestDTO và trả về ID vừa tạo
    int addTask(TaskRequestDTO requestDTO) throws Exception;

    // Xóa Task theo ID (đúng chữ ký đề bài), ném Exception nếu không tồn tại
    void deleteTask(String id) throws Exception;

    // Xóa Task theo ID đóng gói trong RequestDTO
    void deleteTask(TaskRequestDTO requestDTO) throws Exception;

    // Lấy danh sách Task sắp xếp tăng dần theo ID (đúng chữ ký đề bài)
    List<Task> getDataTasks();

    // Lấy danh sách Task từ Repository, tính Time và ánh xạ TaskType sang ResponseDTO
    List<TaskResponseDTO> getDisplayTasks() throws Exception;

    // Kiểm tra danh sách Task trong Repository có đang rỗng hay không
    boolean isEmpty();
}
