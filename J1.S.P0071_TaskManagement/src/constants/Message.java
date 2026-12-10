package constants;

// Lớp chứa toàn bộ menu, nhãn nhập liệu, tiêu đề bảng và thông báo lỗi
public final class Message {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Message() {
    }

    // Menu chính theo giao diện mẫu đề bài
    public static final String MENU
            = "========= Task program =========\n"
            + "    1. Add Task\n"
            + "    2. Delete task\n"
            + "    3. Display Task\n"
            + "    4. exit";
    public static final String INPUT_CHOICE = "Enter your choice: ";

    // Tiêu đề các màn hình chức năng
    public static final String ADD_TASK_TITLE = "------------Add Task---------------";
    public static final String DELETE_TASK_TITLE = "---------Del Task------";
    public static final String DISPLAY_TASK_TITLE
            = "----------------------------------------- Task ---------------------------------------";

    // Lời nhắc nhập thông tin Task
    public static final String INPUT_REQUIREMENT_NAME = "Requirement Name:";
    public static final String INPUT_TASK_TYPE = "Task Type:";
    public static final String INPUT_DATE = "Date:";
    public static final String INPUT_PLAN_FROM = "From:";
    public static final String INPUT_PLAN_TO = "To:";
    public static final String INPUT_ASSIGNEE = "Assignee: ";
    public static final String INPUT_REVIEWER = "Reviewer: ";
    public static final String INPUT_DELETE_ID = "ID:";

    // Định dạng tiêu đề và từng dòng bảng hiển thị Task (có khoảng cách giữa các cột tránh dính chữ)
    public static final String TASK_TABLE_HEADER
            = String.format("%-5s %-15s %-12s %-12s %-8s %-12s %-12s",
                    "ID", "Name", "Task Type", "Date", "Time", "Assignee", "Reviewer");
    public static final String TASK_ROW_FORMAT = "%-5d %-15s %-12s %-12s %-8.1f %-12s %-12s";
    public static final String UNKNOWN_TASK_TYPE = "Unknown";

    // Thông báo trạng thái thành công / thoát
    public static final String ADD_SUCCESS = "Add task successfully with ID: %d";
    public static final String DELETE_SUCCESS = "Delete task successfully.";
    public static final String EXIT_MESSAGE = "Goodbye!";

    // Các thông báo lỗi
    public static final String EMPTY_INPUT = "Input must not be empty.";
    public static final String INVALID_NUMBER = "Input must be a valid number.";
    public static final String INVALID_CHOICE_RANGE = "Choice must be in range %d - %d.";
    public static final String INVALID_TASK_TYPE = "Task Type ID must be in range 1 - 4 (1: Code, 2: Test, 3: Design, 4: Review).";
    public static final String INVALID_DATE = "Date must be a valid date in format dd-MM-yyyy.";
    public static final String INVALID_PLAN_FROM = "Plan From must be from 8.0 to 17.0 with step 0.5 (8.0, 8.5, ..., 17.0).";
    public static final String INVALID_PLAN_TO = "Plan To must be greater than Plan From (%.1f), at most 17.5, with step 0.5.";
    public static final String POSITIVE_ID = "ID must be a positive integer.";
    public static final String EMPTY_TASK_LIST = "Task list is empty.";
    public static final String TASK_NOT_FOUND = "Task ID does not exist in database.";
    public static final String TASK_OVERLAP = "Assignee already has an overlapping task on this date.";
}
