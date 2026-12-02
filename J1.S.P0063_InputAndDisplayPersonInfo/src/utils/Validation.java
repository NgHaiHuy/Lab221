package utils;

import constants.Constants;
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

    // Kiểm tra lựa chọn menu là số nguyên nằm trong khoảng [min, max]
    public static int getChoice(String input, int min, int max) throws Exception {
        if (input == null || input.trim().isEmpty()) {
            throw new Exception(Message.INVALID_DIGIT);
        }
        int choice;
        try {
            choice = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new Exception(Message.INVALID_DIGIT);
        }
        if (choice < min || choice > max) {
            throw new Exception(Message.INVALID_CHOICE_RANGE);
        }
        return choice;
    }

    // Kiểm tra chuỗi lương hợp lệ: không rỗng, phải là số và lớn hơn 0
    public static double validateSalary(String sSalary) throws Exception {
        if (sSalary == null || sSalary.trim().isEmpty()) {
            throw new Exception(Message.EMPTY_SALARY);
        }
        double salary;
        try {
            salary = Double.parseDouble(sSalary.trim());
        } catch (NumberFormatException e) {
            throw new Exception(Message.INVALID_DIGIT);
        }
        if (salary <= Constants.MIN_SALARY) {
            throw new Exception(Message.INVALID_SALARY_POSITIVE);
        }
        return salary;
    }
}
