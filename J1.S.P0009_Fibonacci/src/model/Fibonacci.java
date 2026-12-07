package model;

// Lớp thực thể (Entity) chỉ lưu dữ liệu gốc là số lượng phần tử Fibonacci cần tính
public class Fibonacci {

    // Số lượng phần tử của dãy Fibonacci
    private int count;

    // Constructor không tham số
    public Fibonacci() {
    }

    // Constructor có tham số
    public Fibonacci(int count) {
        this.count = count;
    }

    // Getter và Setter
    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    // Trả về chuỗi biểu diễn số lượng phần tử đang lưu
    @Override
    public String toString() {
        return String.valueOf(count);
    }
}
