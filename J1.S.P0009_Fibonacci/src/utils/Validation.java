package utils;

import constants.Message;

// Lớp tiện ích chứa các hàm kiểm tra dữ liệu đầu vào
public final class Validation {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Validation() {
    }

    // Kiểm tra số truyền vào phải là số nguyên dương (> 0)
    public static int validatePositiveInteger(int number) throws Exception {
        if (number <= 0) {
            throw new Exception(Message.POSITIVE_NUMBER);
        }
        return number;
    }
}
