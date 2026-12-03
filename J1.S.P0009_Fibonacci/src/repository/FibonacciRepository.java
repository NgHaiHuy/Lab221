package repository;

import model.Fibonacci;

// Lớp Repository lưu trữ dãy Fibonacci trong bộ nhớ (SRP & LSP)
public class FibonacciRepository implements IFibonacciRepository {

    // Lưu đối tượng Fibonacci đã tính
    private Fibonacci fibonacci;

    // Constructor không tham số
    public FibonacciRepository() {
    }

    // Lưu đối tượng Fibonacci vào bộ nhớ
    @Override
    public void save(Fibonacci fibonacci) {
        this.fibonacci = fibonacci;
    }

    // Lấy đối tượng Fibonacci đang lưu
    @Override
    public Fibonacci find() {
        return fibonacci;
    }

    // Kiểm tra kho dữ liệu có đang trống hay không
    @Override
    public boolean isEmpty() {
        return fibonacci == null;
    }
}
