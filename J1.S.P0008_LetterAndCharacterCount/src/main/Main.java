package main;

import constants.Message;
import controller.CounterController;
import dto.CounterRequestDTO;
import java.util.Scanner;
import utils.Validation;

// Điểm bắt đầu chương trình: nhận input từ bàn phím, validate và gọi Controller
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CounterController controller = new CounterController();

        while (true) {
            try {
                // Hiển thị lời nhắc và đọc chuỗi người dùng nhập
                System.out.println(Message.INPUT_CONTENT);
                // Kiểm tra chuỗi hợp lệ ngay tại Main qua utils.Validation
                String content = Validation.getString(sc.nextLine());

                // Đóng gói vào RequestDTO và gửi sang Controller xử lý
                CounterRequestDTO requestDTO = new CounterRequestDTO(content);
                controller.countText(requestDTO);
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
