package view;

import constants.Message;
import dto.TaskResponseDTO;
import java.util.List;

// Lớp View chỉ chịu trách nhiệm hiển thị bảng Task và thông báo kết quả ra console (SRP & LSP)
public class TaskView implements ITaskView {

    // Danh sách dữ liệu hiển thị nhận từ Controller
    private List<TaskResponseDTO> taskList;

    // Gán danh sách TaskResponseDTO để chuẩn bị hiển thị
    @Override
    public void setTaskList(List<TaskResponseDTO> taskList) {
        this.taskList = taskList;
    }

    // In tiêu đề, header cột và từng dòng Task ra console theo đúng giao diện mẫu
    @Override
    public void display() {
        if (taskList == null || taskList.isEmpty()) {
            return;
        }
        System.out.println(Message.DISPLAY_TASK_TITLE);
        System.out.println(Message.TASK_TABLE_HEADER);
        for (TaskResponseDTO task : taskList) {
            System.out.println(task);
        }
    }

    // In thông báo kết quả ra console
    @Override
    public void displayMessage(String message) {
        System.out.println(message);
    }
}
