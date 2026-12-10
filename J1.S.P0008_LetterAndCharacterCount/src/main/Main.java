package main;

import constants.Message;
import controller.CounterController;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import java.util.Scanner;
import utils.Validation;
import view.CounterView;

// Điểm bắt đầu chương trình: nhận input từ bàn phím, validate, gọi Controller rồi đưa kết quả sang View
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CounterController controller = new CounterController();
        CounterView view = new CounterView();

        while (true) {
            try {
                // Hiển thị lời nhắc và đọc chuỗi người dùng nhập
                System.out.println(Message.INPUT_CONTENT);
                // Kiểm tra chuỗi hợp lệ ngay tại Main qua utils.Validation
                String content = Validation.getString(sc.nextLine());

                // Đóng gói vào RequestDTO, gọi Controller lấy ResponseDTO rồi truyền sang View hiển thị
                CounterRequestDTO requestDTO = new CounterRequestDTO(content);
                CounterResponseDTO responseDTO = controller.countText(requestDTO);
                view.setResponseDTO(responseDTO);
                view.display();
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
