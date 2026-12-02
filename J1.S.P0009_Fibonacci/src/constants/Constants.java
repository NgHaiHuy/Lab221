package constants;

// Lớp chứa các hằng số dùng chung trong chương trình
public final class Constants {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Constants() {
    }

    // Số lượng phần tử trong dãy Fibonacci cần hiển thị
    public static final int FIBONACCI_COUNT = 45;
    // Giá trị đánh dấu phần tử chưa được tính trong mảng lưu tạm (memo)
    public static final long UNCOMPUTED = -1L;
    // Chuỗi rỗng dùng khi không có dữ liệu
    public static final String EMPTY_STRING = "";
}
