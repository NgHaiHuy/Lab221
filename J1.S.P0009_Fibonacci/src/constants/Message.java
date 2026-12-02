package constants;

// Lớp chứa toàn bộ thông báo và nhãn hiển thị trong chương trình
public final class Message {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Message() {
    }

    // Tiêu đề và dấu phân cách khi hiển thị dãy Fibonacci
    public static final String TITLE_FIBONACCI = "The %d sequence fibonacci:";
    public static final String SEPARATOR = ", ";

    // Các thông báo lỗi
    public static final String POSITIVE_NUMBER = "Please input positive number";
    public static final String EMPTY_SEQUENCE = "Fibonacci sequence is empty";
}
