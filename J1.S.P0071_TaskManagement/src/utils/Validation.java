package utils;

import constants.Constants;
import constants.Message;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

// Lớp tiện ích kiểm tra dữ liệu đầu vào (chỉ được gọi tại Main)
public final class Validation {

    // Constructor private để không cho tạo đối tượng từ bên ngoài
    private Validation() {
    }

    // Kiểm tra chuỗi không bị null hoặc rỗng và cắt khoảng trắng hai đầu
    public static String getString(String input) throws Exception {
        try {
            String trimmed = input.trim();
            if (trimmed.isEmpty()) {
                throw new Exception(Message.EMPTY_INPUT);
            }
            return trimmed;
        } catch (NullPointerException e) {
            throw new Exception(Message.EMPTY_INPUT);
        }
    }

    // Kiểm tra lựa chọn menu là số nguyên trong khoảng [min, max] bằng lớp Wrapper Integer
    public static int getChoice(String input, int min, int max) throws Exception {
        int choice = parseInteger(input);
        if (choice < min || choice > max) {
            throw new Exception(String.format(Message.INVALID_CHOICE_RANGE, min, max));
        }
        return choice;
    }

    // Kiểm tra mã loại công việc TaskTypeID nằm trong khoảng 1 - 4
    public static int getTaskTypeId(String input) throws Exception {
        int typeId = parseInteger(input);
        if (typeId < Constants.MIN_TASK_TYPE_ID || typeId > Constants.MAX_TASK_TYPE_ID) {
            throw new Exception(Message.INVALID_TASK_TYPE);
        }
        return typeId;
    }

    // Kiểm tra ID là số nguyên dương (> 0)
    public static int getPositiveInteger(String input) throws Exception {
        int value = parseInteger(input);
        if (value <= 0) {
            throw new Exception(Message.POSITIVE_ID);
        }
        return value;
    }

    // Kiểm tra ngày hợp lệ theo đúng định dạng dd-MM-yyyy bằng SimpleDateFormat
    public static String getValidDate(String input) throws Exception {
        String text = getString(input);
        SimpleDateFormat sdf = new SimpleDateFormat(Constants.DATE_FORMAT);
        // Tắt chế độ lenient để từ chối các ngày không có thật (vd: 31-02-2015)
        sdf.setLenient(false);
        try {
            Date parsed = sdf.parse(text);
            // Đảm bảo chuỗi đầu vào khớp chính xác định dạng dd-MM-yyyy
            if (!sdf.format(parsed).equals(text)) {
                throw new Exception(Message.INVALID_DATE);
            }
            return text;
        } catch (ParseException e) {
            throw new Exception(Message.INVALID_DATE);
        }
    }

    // Kiểm tra giờ bắt đầu (Plan From): từ 8.0 đến 17.0 với bước nhảy 0.5
    public static double getPlanFrom(String input) throws Exception {
        double from = parseDouble(input);
        if (from < Constants.MIN_PLAN_FROM || from > Constants.MAX_PLAN_FROM || !isValidStep(from)) {
            throw new Exception(Message.INVALID_PLAN_FROM);
        }
        return from;
    }

    // Kiểm tra giờ kết thúc (Plan To): lớn hơn Plan From, tối đa 17.5 và bước nhảy 0.5
    public static double getPlanTo(String input, double planFrom) throws Exception {
        double to = parseDouble(input);
        if (to <= planFrom || to > Constants.MAX_PLAN_TO || !isValidStep(to)) {
            throw new Exception(String.format(Locale.US, Message.INVALID_PLAN_TO, planFrom));
        }
        return to;
    }

    // Hàm phụ chuyển chuỗi sang số nguyên bằng Wrapper Integer (bắt NullPointerException & NumberFormatException)
    private static int parseInteger(String input) throws Exception {
        try {
            return Integer.parseInt(input.trim());
        } catch (NullPointerException | NumberFormatException e) {
            throw new Exception(Message.INVALID_NUMBER);
        }
    }

    // Hàm phụ chuyển chuỗi sang số thực bằng Wrapper Double (chặn hậu tố f/d như 9.5f, 8.0d)
    private static double parseDouble(String input) throws Exception {
        try {
            String trimmed = input.trim();
            if (!trimmed.matches(Constants.DECIMAL_REGEX)) {
                throw new Exception(Message.INVALID_NUMBER);
            }
            return Double.parseDouble(trimmed);
        } catch (NullPointerException | NumberFormatException e) {
            throw new Exception(Message.INVALID_NUMBER);
        }
    }

    // Kiểm tra giờ có phải bội số của 0.5 hay không (vd: 8.0, 8.5, 9.0...)
    private static boolean isValidStep(double value) {
        return value % Constants.PLAN_STEP == 0;
    }
}
