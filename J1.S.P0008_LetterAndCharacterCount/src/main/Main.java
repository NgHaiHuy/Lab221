package main;

import controller.CounterController;

// Điểm bắt đầu của chương trình
public class Main {

    public static void main(String[] args) {
        // Khởi tạo Controller và chạy chương trình
        CounterController controller = new CounterController();
        controller.run();
    }
}
