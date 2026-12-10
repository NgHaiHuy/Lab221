package controller;

import constants.Message;
import dto.CounterRequestDTO;
import dto.CounterResponseDTO;
import service.CounterService;

// Lớp Controller chỉ điều phối gọi Service và trả kết quả về Main (không Scanner, không Validation, không View/System.out)
public class CounterController {

    private CounterService counterService;

    // Constructor khởi tạo Service
    public CounterController() {
        counterService = new CounterService();
    }

    // Nhận RequestDTO từ Main -> gọi Service xử lý -> trả CounterResponseDTO về cho Main hiển thị
    public CounterResponseDTO countText(CounterRequestDTO requestDTO) throws Exception {
        CounterResponseDTO responseDTO = counterService.countLettersAndCharacters(requestDTO);
        if (responseDTO == null) {
            throw new Exception(Message.EMPTY_RESULT);
        }
        return responseDTO;
    }
}
