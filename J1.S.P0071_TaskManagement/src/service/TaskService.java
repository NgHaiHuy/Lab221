package service;

import constants.Constants;
import constants.Message;
import constants.TaskType;
import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.Task;
import repository.ITaskRepository;

// Lớp Service xử lý toàn bộ nghiệp vụ thêm, xóa, kiểm tra trùng lịch, sắp xếp và tính toán Task (SRP, OCP, DIP)
public class TaskService implements ITaskService {

    // Phụ thuộc vào interface ITaskRepository thay vì lớp cụ thể (DIP)
    private final ITaskRepository taskRepository;

    // Tiêm ITaskRepository qua constructor (Constructor Injection)
    public TaskService(ITaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Kiểm tra trùng lịch của Assignee trong cùng Date, tạo ID tăng dần và lưu Task vào Repository
    @Override
    public int addTask(String requirementName, String assignee, String reviewer,
            String taskTypeID, String date, String planFrom, String planTo) throws Exception {
        int typeId = Integer.parseInt(taskTypeID.trim());
        double from = Double.parseDouble(planFrom.trim());
        double to = Double.parseDouble(planTo.trim());

        // Kiểm tra nghiệp vụ: cùng Assignee và cùng Date không được chồng khung giờ
        if (isOverlapping(assignee, date, from, to)) {
            throw new Exception(Message.TASK_OVERLAP);
        }

        // Cấp ID tự tăng không trùng lại ID đã xóa và lưu dữ liệu gốc vào Repository
        int nextId = taskRepository.getLastId() + Constants.ID_STEP;
        Task task = new Task(nextId, typeId, requirementName, date, from, to, assignee, reviewer);
        taskRepository.save(task);
        return nextId;
    }

    // Quá tải nhận RequestDTO từ Controller rồi chuyển sang hàm addTask chuẩn đề bài
    @Override
    public int addTask(TaskRequestDTO requestDTO) throws Exception {
        return addTask(
                requestDTO.getRequirementName(),
                requestDTO.getAssignee(),
                requestDTO.getReviewer(),
                String.valueOf(requestDTO.getTaskTypeId()),
                requestDTO.getDate(),
                String.valueOf(requestDTO.getPlanFrom()),
                String.valueOf(requestDTO.getPlanTo())
        );
    }

    // Xóa Task theo ID trong Repository, báo lỗi nếu danh sách rỗng hoặc không tìm thấy ID
    @Override
    public void deleteTask(String id) throws Exception {
        if (taskRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_TASK_LIST);
        }
        int taskId = Integer.parseInt(id.trim());
        boolean deleted = taskRepository.deleteById(taskId);
        if (!deleted) {
            throw new Exception(Message.TASK_NOT_FOUND);
        }
    }

    // Quá tải xóa Task nhận RequestDTO từ Controller
    @Override
    public void deleteTask(TaskRequestDTO requestDTO) throws Exception {
        deleteTask(String.valueOf(requestDTO.getId()));
    }

    // Lấy toàn bộ Task từ Repository và sắp xếp tăng dần theo ID
    @Override
    public List<Task> getDataTasks() {
        List<Task> tasks = taskRepository.findAll();
        tasks.sort(Comparator.comparingInt(Task::getId));
        return tasks;
    }

    // Đọc danh sách Task từ Repository, tính Time = PlanTo - PlanFrom và đóng gói sang ResponseDTO
    @Override
    public List<TaskResponseDTO> getDisplayTasks() throws Exception {
        List<Task> tasks = getDataTasks();
        if (tasks.isEmpty()) {
            throw new Exception(Message.EMPTY_TASK_LIST);
        }

        List<TaskResponseDTO> responseList = new ArrayList<>();
        for (Task task : tasks) {
            // Tính tổng thời gian thực hiện và tra tên loại Task từ enum TaskType
            double time = task.getPlanTo() - task.getPlanFrom();
            String taskTypeName = TaskType.getNameById(task.getTaskTypeId());
            responseList.add(new TaskResponseDTO(
                    task.getId(),
                    task.getRequirementName(),
                    taskTypeName,
                    task.getDate(),
                    time,
                    task.getAssignee(),
                    task.getReviewer()
            ));
        }
        return responseList;
    }

    // Kiểm tra kho dữ liệu có đang rỗng hay không
    @Override
    public boolean isEmpty() {
        return taskRepository.isEmpty();
    }

    // Kiểm tra xem Assignee có đang bị trùng khung giờ với Task nào cùng ngày trong Repository không
    private boolean isOverlapping(String assignee, String date, double planFrom, double planTo) {
        List<Task> existingTasks = taskRepository.findAll();
        for (Task existing : existingTasks) {
            boolean sameAssignee = existing.getAssignee().equalsIgnoreCase(assignee);
            boolean sameDate = existing.getDate().equals(date);
            boolean timeOverlap = planFrom < existing.getPlanTo() && planTo > existing.getPlanFrom();
            if (sameAssignee && sameDate && timeOverlap) {
                return true;
            }
        }
        return false;
    }
}
