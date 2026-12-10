package main;

import constants.Constants;
import controller.FibonacciController;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import repository.FibonacciRepository;
import repository.IFibonacciRepository;
import service.FibonacciService;
import service.IFibonacciService;
import utils.Validation;
import view.FibonacciView;
import view.IFibonacciView;

// Điểm bắt đầu chương trình: wiring dependency, validate đầu vào, gọi Controller rồi đưa kết quả sang View
public class Main {

    public static void main(String[] args) {
        // Khởi tạo Repository, Service, Controller và View (Wiring / DI)
        IFibonacciRepository repository = new FibonacciRepository();
        IFibonacciService service = new FibonacciService(repository);
        FibonacciController controller = new FibonacciController(service);
        IFibonacciView view = new FibonacciView();

        try {
            // Kiểm tra số lượng phần tử hợp lệ ngay tại Main qua utils.Validation
            int count = Validation.validatePositiveInteger(Constants.FIBONACCI_COUNT);
            FibonacciRequestDTO requestDTO = new FibonacciRequestDTO(count);

            // Gọi Controller lấy kết quả rồi truyền sang View để hiển thị
            FibonacciResponseDTO responseDTO = controller.generateFibonacci(requestDTO);
            view.setResponseDTO(responseDTO);
            view.display();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
