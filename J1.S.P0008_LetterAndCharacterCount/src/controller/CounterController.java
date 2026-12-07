package controller;

import constants.Message;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import service.CounterService;
import view.CounterView;

// Lớp Controller chỉ điều phối dữ liệu giữa Service và View (không dùng Scanner, không gọi Validation)
public class CounterController {

    private CounterService counterService;
    private CounterView counterView;

    // Constructor khởi tạo Service và View
    public CounterController() {
        counterService = new CounterService();
        counterView = new CounterView();
    }

    // Nhận RequestDTO từ Main -> gọi Service xử lý -> đẩy kết quả sang View hiển thị
    public void countText(CounterRequestDTO requestDTO) throws Exception {
        CounterResponseDTO responseDTO = counterService.countLettersAndCharacters(requestDTO);
        if (responseDTO == null) {
            throw new Exception(Message.EMPTY_RESULT);
        }
        counterView.setResponseDTO(responseDTO);
        counterView.display();
    }
}
