package repository;

import model.Fibonacci;

// Interface quy định các thao tác lưu trữ và truy xuất dãy Fibonacci (DIP & ISP)
public interface IFibonacciRepository {

    // Lưu đối tượng Fibonacci vào kho dữ liệu
    void save(Fibonacci fibonacci);

    // Lấy đối tượng Fibonacci đang lưu
    Fibonacci find();

    // Kiểm tra kho dữ liệu có đang rỗng hay không
    boolean isEmpty();
}
