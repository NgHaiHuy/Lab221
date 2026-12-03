package constants;

// Lớp chứa các hằng số dùng chung trong chương trình
public final class Constants {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Constants() {
    }

    // Số lượng Person cần nhập theo đề bài
    public static final int MAX_PERSONS = 3;
    // Mức lương tối thiểu (lương phải lớn hơn 0)
    public static final double MIN_SALARY = 0;

    // Các lựa chọn trong Menu
    public static final int MIN_CHOICE = 1;
    public static final int MAX_CHOICE = 3;
    public static final int CHOICE_INPUT = 1;
    public static final int CHOICE_DISPLAY = 2;
    public static final int CHOICE_EXIT = 3;

    // Ký tự xuống dòng và chuỗi rỗng
    public static final String NEW_LINE = "\n";
    public static final String EMPTY_STRING = "";
}
