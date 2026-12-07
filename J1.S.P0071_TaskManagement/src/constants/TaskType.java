package constants;

// Enum lưu cố định 4 loại công việc (TaskType) theo đề bài
public enum TaskType {

    CODE(1, "Code"),
    TEST(2, "Test"),
    DESIGN(3, "Design"),
    REVIEW(4, "Review");

    // Mã loại công việc và tên tương ứng
    private final int id;
    private final String name;

    TaskType(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Lấy mã loại công việc
    public int getId() {
        return id;
    }

    // Lấy tên loại công việc
    public String getName() {
        return name;
    }

    // Tra tên loại công việc theo ID (1 - 4)
    public static String getNameById(int id) {
        for (TaskType type : TaskType.values()) {
            if (type.getId() == id) {
                return type.getName();
            }
        }
        return Message.UNKNOWN_TASK_TYPE;
    }
}
