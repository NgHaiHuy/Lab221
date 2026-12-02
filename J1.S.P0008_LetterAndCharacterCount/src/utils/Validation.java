package utils;

import constants.Message;

// Lớp tiện ích chứa các hàm kiểm tra dữ liệu đầu vào
public final class Validation {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Validation() {
    }

    // Kiểm tra chuỗi không bị null hoặc rỗng và cắt khoảng trắng hai đầu
    public static String getString(String input) throws Exception {
        if (input == null || input.trim().isEmpty()) {
            throw new Exception(Message.EMPTY_INPUT);
        }
        return input.trim();
    }
}
