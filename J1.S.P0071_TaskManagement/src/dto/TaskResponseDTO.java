package dto;

import constants.Message;
import java.util.Locale;

// Đối tượng đóng gói dữ liệu hiển thị của một Task trả về từ Service sang Controller và View
public class TaskResponseDTO {

    // Các cột hiển thị theo giao diện bảng đề bài (bao gồm taskTypeName và time = planTo - planFrom)
    private int id;
    private String requirementName;
    private String taskTypeName;
    private String date;
    private double time;
    private String assignee;
    private String reviewer;

    // Constructor không tham số
    public TaskResponseDTO() {
    }

    // Constructor đầy đủ tham số
    public TaskResponseDTO(int id, String requirementName, String taskTypeName,
            String date, double time, String assignee, String reviewer) {
        this.id = id;
        this.requirementName = requirementName;
        this.taskTypeName = taskTypeName;
        this.date = date;
        this.time = time;
        this.assignee = assignee;
        this.reviewer = reviewer;
    }

    // Getter và Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRequirementName() {
        return requirementName;
    }

    public void setRequirementName(String requirementName) {
        this.requirementName = requirementName;
    }

    public String getTaskTypeName() {
        return taskTypeName;
    }

    public void setTaskTypeName(String taskTypeName) {
        this.taskTypeName = taskTypeName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) {
        this.assignee = assignee;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    // Định dạng một dòng thông tin Task thẳng cột (dùng Locale.US để luôn hiển thị dấu chấm 8.0)
    @Override
    public String toString() {
        return String.format(Locale.US, Message.TASK_ROW_FORMAT,
                id, requirementName, taskTypeName, date, time, assignee, reviewer);
    }
}
