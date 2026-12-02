package constants;

// Lớp chứa toàn bộ thông báo, menu và nhãn hiển thị trong chương trình
public final class Message {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Message() {
    }

    // Tiêu đề và các mục trong Menu
    public static final String PROGRAM_HEADER = "=====Management Person programer=====";
    public static final String MENU_OPTION_1 = "1. Input person information";
    public static final String MENU_OPTION_2 = "2. Show 3 persons information by ascending of salary";
    public static final String MENU_OPTION_3 = "3. Exit";
    public static final String INPUT_CHOICE = "Please choice one option: ";

    // Tiêu đề và lời nhắc nhập thông tin Person
    public static final String INPUT_PERSON_TITLE = "Input Information of Person";
    public static final String INPUT_NAME = "Please input name:";
    public static final String INPUT_ADDRESS = "Please input address:";
    public static final String INPUT_SALARY = "Please input salary:";

    // Nhãn hiển thị thông tin Person
    public static final String DISPLAY_PERSON_HEADER = "Information of Person you have entered:";
    public static final String LABEL_NAME = "Name:";
    public static final String LABEL_ADDRESS = "Address:";
    public static final String LABEL_SALARY = "Salary:";

    // Các thông báo lỗi (đúng nội dung theo đề bài)
    public static final String EMPTY_INPUT = "Input must not be empty.";
    public static final String EMPTY_SALARY = "You must input Salary.";
    public static final String INVALID_DIGIT = "You must input digit.";
    public static final String INVALID_SALARY_POSITIVE = "Salary is greater than zero";
    public static final String INVALID_CHOICE_RANGE = "Please enter a number from 1 to 3.";
    public static final String EMPTY_PERSON_LIST = "Can't Sort Person";
    public static final String EXIT_MESSAGE = "Goodbye!";
}
