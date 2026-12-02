package controller;

import constants.Constants;
import constants.Message;
import dto.FibonacciRequestDTO;
import dto.FibonacciResponseDTO;
import model.FibonacciModel;
import utils.Validation;
import view.FibonacciView;

// Lớp Controller nhận yêu cầu và điều phối dữ liệu giữa Model với View
public class FibonacciController {

    private FibonacciModel fibonacciModel;
    private FibonacciView fibonacciView;

    // Constructor khởi tạo Model và View
    public FibonacciController() {
        fibonacciModel = new FibonacciModel();
        fibonacciView = new FibonacciView();
    }

    // Luồng chính: lấy yêu cầu số lượng -> gọi Model tính -> đẩy kết quả sang View hiển thị
    public void run() {
        try {
            // Kiểm tra số lượng phần tử hợp lệ rồi đóng gói vào RequestDTO
            int count = Validation.validatePositiveInteger(Constants.FIBONACCI_COUNT);
            FibonacciRequestDTO requestDTO = new FibonacciRequestDTO(count);

            // Gửi yêu cầu sang Model để tính dãy Fibonacci
            FibonacciResponseDTO responseDTO = fibonacciModel.generateFibonacci(requestDTO);
            if (responseDTO == null || responseDTO.getSequence() == null || responseDTO.getSequence().isEmpty()) {
                throw new Exception(Message.EMPTY_SEQUENCE);
            }

            // Gửi kết quả sang View để in ra màn hình
            fibonacciView.setResponseDTO(responseDTO);
            fibonacciView.display();
        } catch (Exception e) {
            // Nếu có lỗi thì nhờ View hiển thị thông báo lỗi
            fibonacciView.displayMessage(e.getMessage());
        }
    }
}
