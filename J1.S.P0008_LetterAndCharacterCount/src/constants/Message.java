package constants;

// Lớp chứa toàn bộ thông báo và nhãn hiển thị trong chương trình
public final class Message {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Message() {
    }

    // Thông báo yêu cầu người dùng nhập nội dung
    public static final String INPUT_CONTENT = "Enter your content:";

    // Các thông báo lỗi
    public static final String EMPTY_INPUT = "Input must not be empty";
    public static final String EMPTY_RESULT = "No content to count";
}
