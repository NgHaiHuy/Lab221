package controller;

import constants.Message;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.Scanner;
import service.CounterService;
import view.CounterView;

// Lớp Controller chỉ nhận input thô từ người dùng và điều phối giữa Service với View (không gọi Validation)
public class CounterController {

    // Scanner chỉ được dùng trong Controller để nhận dữ liệu từ người dùng
    private Scanner sc;
    private CounterService counterService;
    private CounterView counterView;

    // Constructor khởi tạo Scanner, Service và View
    public CounterController() {
        sc = new Scanner(System.in);
        counterService = new CounterService();
        counterView = new CounterView();
    }

    // Luồng chính: nhận input thô -> gửi RequestDTO sang Service -> đẩy kết quả sang View hiển thị
    public void run() {
        while (true) {
            try {
                // Yêu cầu View hiển thị lời nhắc nhập
                counterView.displayMessage(Message.INPUT_CONTENT);
                // Đọc chuỗi thô người dùng nhập, không validate tại Controller
                String rawContent = sc.nextLine();

                // Đóng gói dữ liệu vào RequestDTO và gửi sang Service xử lý
                CounterRequestDTO requestDTO = new CounterRequestDTO(rawContent);
                CounterResponseDTO responseDTO = counterService.countLettersAndCharacters(requestDTO);
                if (responseDTO == null) {
                    throw new Exception(Message.EMPTY_RESULT);
                }

                // Truyền kết quả sang View để in ra màn hình
                counterView.setResponseDTO(responseDTO);
                counterView.display();
                break;
            } catch (Exception e) {
                // Nếu có lỗi thì nhờ View hiển thị thông báo lỗi
                counterView.displayMessage(e.getMessage());
            }
        }
    }
}
