package constants;

// Lớp chứa các hằng số dùng chung trong chương trình quản lý Task
public final class Constants {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Constants() {
    }

    // Phạm vi lựa chọn Menu
    public static final int MIN_CHOICE = 1;
    public static final int MAX_CHOICE = 4;
    public static final int CHOICE_ADD = 1;
    public static final int CHOICE_DELETE = 2;
    public static final int CHOICE_DISPLAY = 3;
    public static final int CHOICE_EXIT = 4;

    // Phạm vi mã loại công việc (TaskTypeID: 1 - 4)
    public static final int MIN_TASK_TYPE_ID = 1;
    public static final int MAX_TASK_TYPE_ID = 4;

    // Định dạng ngày hợp lệ theo đề bài
    public static final String DATE_FORMAT = "dd-MM-yyyy";

    // Biểu thức kiểm tra số thực dương (chặn hậu tố chữ như 9.5f, 8.0d)
    public static final String DECIMAL_REGEX = "^\\d+(\\.\\d+)?$";

    // Khoảng thời gian làm việc hợp lệ (8.0 -> 17.5, bước nhảy 0.5)
    public static final double MIN_PLAN_FROM = 8.0;
    public static final double MAX_PLAN_FROM = 17.0;
    public static final double MAX_PLAN_TO = 17.5;
    public static final double PLAN_STEP = 0.5;

    // ID mặc định khi danh sách chưa có task nào
    public static final int INITIAL_LAST_ID = 0;
    public static final int ID_STEP = 1;
}
