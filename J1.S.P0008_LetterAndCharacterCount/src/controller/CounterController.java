package controller;

import constants.Message;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.Scanner;
import model.CounterModel;
import utils.Validation;
import view.CounterView;

// Lớp Controller nhận input từ người dùng và điều phối giữa Model với View
public class CounterController {

    // Scanner chỉ được dùng trong Controller để nhận dữ liệu từ người dùng
    private Scanner sc;
    private CounterModel counterModel;
    private CounterView counterView;

    // Constructor khởi tạo Scanner, Model và View
    public CounterController() {
        sc = new Scanner(System.in);
        counterModel = new CounterModel();
        counterView = new CounterView();
    }

    // Luồng chính: nhận input -> gửi sang Model xử lý -> đẩy kết quả sang View hiển thị
    public void run() {
        while (true) {
            try {
                // Yêu cầu View hiển thị lời nhắc nhập
                counterView.displayMessage(Message.INPUT_CONTENT);
                // Đọc và kiểm tra chuỗi người dùng nhập
                String content = Validation.getString(sc.nextLine());

                // Đóng gói dữ liệu vào RequestDTO và gửi sang Model xử lý
                CounterRequestDTO requestDTO = new CounterRequestDTO(content);
                CounterResponseDTO responseDTO = counterModel.countLettersAndCharacters(requestDTO);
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
