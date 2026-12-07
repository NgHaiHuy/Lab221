package view;

import dto.TaskResponseDTO;
import java.util.List;

// Interface quy định các thao tác hiển thị danh sách Task và thông báo ra màn hình (DIP & ISP)
public interface ITaskView {

    // Gán danh sách TaskResponseDTO cần hiển thị
    void setTaskList(List<TaskResponseDTO> taskList);

    // Hiển thị bảng danh sách Task ra console
    void display();

    // Hiển thị thông báo kết quả ra console
    void displayMessage(String message);
}
