package main;

import constants.Constants;
import controller.FibonacciController;
import dto.FibonacciRequestDTO;
import repository.FibonacciRepository;
import repository.IFibonacciRepository;
import service.FibonacciService;
import service.IFibonacciService;
import utils.Validation;
import view.FibonacciView;
import view.IFibonacciView;

// Điểm bắt đầu chương trình: wiring dependency, validate đầu vào và gọi Controller
public class Main {

    public static void main(String[] args) {
        // Khởi tạo Repository, Service, View và tiêm phụ thuộc vào Controller
        IFibonacciRepository repository = new FibonacciRepository();
        IFibonacciService service = new FibonacciService(repository);
        IFibonacciView view = new FibonacciView();
        FibonacciController controller = new FibonacciController(service, view);

        try {
            // Kiểm tra số lượng phần tử hợp lệ ngay tại Main qua utils.Validation
            int count = Validation.validatePositiveInteger(Constants.FIBONACCI_COUNT);
            FibonacciRequestDTO requestDTO = new FibonacciRequestDTO(count);

            // Truyền RequestDTO sang Controller để xử lý và hiển thị
            controller.displayFibonacci(requestDTO);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
