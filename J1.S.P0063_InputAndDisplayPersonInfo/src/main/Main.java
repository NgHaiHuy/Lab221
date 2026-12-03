package main;

import controller.PersonController;
import repository.IPersonRepository;
import repository.PersonRepository;
import service.IPersonService;
import service.PersonService;
import view.IPersonView;
import view.PersonView;

// Điểm bắt đầu của chương trình, thực hiện khởi tạo và lắp ghép các tầng (Wiring / DI)
public class Main {

    public static void main(String[] args) {
        // Khởi tạo Repository, Service, View và tiêm phụ thuộc vào Controller
        IPersonRepository repository = new PersonRepository();
        IPersonService service = new PersonService(repository);
        IPersonView view = new PersonView();
        PersonController controller = new PersonController(service, view);

        // Chạy chương trình
        controller.run();
    }
}
