package dto;

// Đối tượng đóng gói dữ liệu đầu vào truyền từ Main qua Controller sang Service
public class FibonacciRequestDTO {

    // Số lượng phần tử Fibonacci cần tính
    private int count;

    // Constructor không tham số
    public FibonacciRequestDTO() {
    }

    // Constructor có tham số
    public FibonacciRequestDTO(int count) {
        this.count = count;
    }

    // Getter và Setter
    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
