package main;

import controller.FibonacciController;
import repository.FibonacciRepository;
import repository.IFibonacciRepository;
import service.FibonacciService;
import service.IFibonacciService;
import view.FibonacciView;
import view.IFibonacciView;

// Điểm bắt đầu của chương trình, thực hiện khởi tạo và lắp ghép các tầng (Wiring / DI)
public class Main {

    public static void main(String[] args) {
        // Khởi tạo Repository, Service, View và tiêm phụ thuộc vào Controller
        IFibonacciRepository repository = new FibonacciRepository();
        IFibonacciService service = new FibonacciService(repository);
        IFibonacciView view = new FibonacciView();
        FibonacciController controller = new FibonacciController(service, view);

        // Chạy chương trình
        controller.run();
    }
}
