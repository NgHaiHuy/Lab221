package main;

import constants.Constants;
import constants.Message;
import controller.TaskController;
import dto.TaskRequestDTO;
import dto.TaskResponseDTO;
import java.util.List;
import java.util.Scanner;
import repository.ITaskRepository;
import repository.TaskRepository;
import service.ITaskService;
import service.TaskService;
import utils.Validation;
import view.ITaskView;
import view.TaskView;

// Điểm bắt đầu chương trình: wiring dependency, giữ Scanner, chạy Menu, gọi Validation, gọi Controller và đẩy kết quả sang View
public class Main {

    public static void main(String[] args) {
        // Khởi tạo Repository, Service, Controller và View (Wiring / DI)
        ITaskRepository repository = new TaskRepository();
        ITaskService service = new TaskService(repository);
        TaskController controller = new TaskController(service);
        ITaskView view = new TaskView();

        // Scanner chỉ được khởi tạo và sử dụng trong Main
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println(Message.MENU);
            int choice = inputChoice(sc);

            switch (choice) {
                case Constants.CHOICE_ADD:
                    handleAddTask(sc, controller, view);
                    break;
                case Constants.CHOICE_DELETE:
                    handleDeleteTask(sc, controller, view);
                    break;
                case Constants.CHOICE_DISPLAY:
                    handleDisplayTasks(controller, view);
                    break;
                case Constants.CHOICE_EXIT:
                    view.displayMessage(Message.EXIT_MESSAGE);
                    return;
            }
        }
    }

    // Đọc và kiểm tra lựa chọn menu (1 - 4) bằng utils.Validation
    private static int inputChoice(Scanner sc) {
        while (true) {
            try {
                System.out.print(Message.INPUT_CHOICE);
                return Validation.getChoice(sc.nextLine(), Constants.MIN_CHOICE, Constants.MAX_CHOICE);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Chức năng 1: Nhập và validate thông tin Task, gọi Controller lưu rồi nhờ View thông báo kết quả
    private static void handleAddTask(Scanner sc, TaskController controller, ITaskView view) {
        System.out.println(Message.ADD_TASK_TITLE);

        String requirementName = inputNonEmptyString(sc, Message.INPUT_REQUIREMENT_NAME);
        int taskTypeId = inputTaskTypeId(sc);
        String date = inputDate(sc);
        double planFrom = inputPlanFrom(sc);
        double planTo = inputPlanTo(sc, planFrom);
        String assignee = inputNonEmptyString(sc, Message.INPUT_ASSIGNEE);
        String reviewer = inputNonEmptyString(sc, Message.INPUT_REVIEWER);

        try {
            TaskRequestDTO requestDTO = new TaskRequestDTO(
                    taskTypeId, requirementName, date, planFrom, planTo, assignee, reviewer);
            int createdId = controller.addTask(requestDTO);
            view.displayMessage(String.format(Message.ADD_SUCCESS, createdId));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Chức năng 2: Kiểm tra danh sách rỗng trước, nhập ID cần xóa, gọi Controller xóa rồi nhờ View thông báo
    private static void handleDeleteTask(Scanner sc, TaskController controller, ITaskView view) {
        System.out.println(Message.DELETE_TASK_TITLE);
        if (controller.isTaskListEmpty()) {
            System.out.println(Message.EMPTY_TASK_LIST);
            return;
        }

        int id = inputPositiveId(sc);
        try {
            TaskRequestDTO requestDTO = new TaskRequestDTO(id);
            controller.deleteTask(requestDTO);
            view.displayMessage(Message.DELETE_SUCCESS);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Chức năng 3: Gọi Controller lấy danh sách Task rồi truyền sang View hiển thị
    private static void handleDisplayTasks(TaskController controller, ITaskView view) {
        try {
            List<TaskResponseDTO> taskList = controller.getDisplayTasks();
            view.setTaskList(taskList);
            view.display();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Nhập chuỗi không rỗng (dùng cho Requirement Name, Assignee, Reviewer)
    private static String inputNonEmptyString(Scanner sc, String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Validation.getString(sc.nextLine());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Nhập mã loại công việc TaskTypeID (1 - 4)
    private static int inputTaskTypeId(Scanner sc) {
        while (true) {
            try {
                System.out.print(Message.INPUT_TASK_TYPE);
                return Validation.getTaskTypeId(sc.nextLine());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Nhập ngày hợp lệ theo định dạng dd-MM-yyyy
    private static String inputDate(Scanner sc) {
        while (true) {
            try {
                System.out.print(Message.INPUT_DATE);
                return Validation.getValidDate(sc.nextLine());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Nhập giờ bắt đầu Plan From (8.0 -> 17.0, bước 0.5)
    private static double inputPlanFrom(Scanner sc) {
        while (true) {
            try {
                System.out.print(Message.INPUT_PLAN_FROM);
                return Validation.getPlanFrom(sc.nextLine());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Nhập giờ kết thúc Plan To (> Plan From và <= 17.5, bước 0.5)
    private static double inputPlanTo(Scanner sc, double planFrom) {
        while (true) {
            try {
                System.out.print(Message.INPUT_PLAN_TO);
                return Validation.getPlanTo(sc.nextLine(), planFrom);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Nhập ID là số nguyên dương để xóa Task
    private static int inputPositiveId(Scanner sc) {
        while (true) {
            try {
                System.out.print(Message.INPUT_DELETE_ID);
                return Validation.getPositiveInteger(sc.nextLine());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
