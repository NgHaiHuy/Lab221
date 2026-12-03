# Java / LAB211 MVC + Service/Repository + SOLID Coding Rules

Khi viết, sửa hoặc gợi ý code cho các bài tập Java / LAB211 (bao gồm repo `~/Lab/Lab221`), luôn tuân thủ nghiêm ngặt các quy tắc sau:

## 1. Phân tách trách nhiệm theo kiến trúc MVC + Service / Repository (Bắt buộc)
- **View (`view/I*View.java`, `view/*View.java`):**
  - **TUYỆT ĐỐI KHÔNG nhận input** (không import/khai báo `Scanner`, không đọc `System.in`, không viết hàm `input*()` trong View).
  - View **chỉ** đảm nhiệm thao tác **output / display**: nhận dữ liệu kết quả qua `setResponseDTO(...)` (hoặc tham số cần in) và hiển thị ra console (`display()`, `displayMenu()`, `displayMessage()`, `displayPrompt()`...).
- **Controller (`controller/*Controller.java`):**
  - Là **nơi duy nhất** khởi tạo `Scanner` và đọc dữ liệu người dùng nhập từ bàn phím.
  - Gọi `utils.Validation` kiểm tra dữ liệu cơ bản, đóng gói đầu vào vào `*RequestDTO`, gọi **`Service`** xử lý, bắt `Exception` để nhờ View in lỗi, và truyền `*ResponseDTO` sang View hiển thị.
  - Không chứa logic tính toán nghiệp vụ và không gọi trực tiếp `Repository` hay `System.out`.
- **Service (`service/I*Service.java`, `service/*Service.java`):**
  - Chứa **toàn bộ logic nghiệp vụ / thuật toán / validate nghiệp vụ** (tính toán, sắp xếp, đếm, tìm kiếm nâng cao...).
  - Nằm giữa `Controller` và `Repository`: nhận `*RequestDTO`, tương tác với `Repository` để lưu/đọc dữ liệu, trả về `*ResponseDTO`.
  - Không dùng `Scanner` và không gọi `System.out`.
- **Repository (`repository/I*Repository.java`, `repository/*Repository.java`):**
  - Chứa cấu trúc lưu trữ dữ liệu (`List`, `Map`, mảng...) và các thao tác truy xuất / CRUD cơ bản (`save`, `findAll`, `findById`, `update`, `delete`, `isEmpty`...).
  - Không chứa logic nghiệp vụ phức tạp, không dùng `Scanner` và không gọi `System.out`.
- **Model (`model/*.java`):**
  - Chỉ chứa các lớp thực thể (Entity): thuộc tính, constructor, getter/setter, `toString()`.
  - Không chứa logic nghiệp vụ/CRUD, không dùng `Scanner`, không gọi `System.out`, không dùng `static`.

## 2. Áp dụng nguyên lý SOLID (Mặc định cho các bài Java)
- **S (Single Responsibility):** Mỗi lớp chỉ đảm nhận đúng 1 trách nhiệm duy nhất theo từng tầng (`Controller`, `View`, `Service`, `Repository`, `Model`, `Validation`).
- **O (Open/Closed):** Thiết kế thông qua interface để dễ mở rộng thêm cách xử lý hoặc cách lưu trữ mới mà không phải sửa code cũ đang chạy.
- **L (Liskov Substitution):** Mọi lớp implement (`*Service`, `*Repository`, `*View`) đều có thể thay thế hoàn toàn cho interface tương ứng mà không làm thay đổi hành vi mong đợi.
- **I (Interface Segregation):** Giữ các interface nhỏ, gọn, đúng chức năng của từng tầng (`I*Service`, `I*Repository`, `I*View`), không ép lớp implement những hàm không cần dùng.
- **D (Dependency Inversion):** Các lớp cấp cao (`Controller`, `Service`) phụ thuộc vào **interface** thay vì lớp cụ thể; truyền dependency qua **Constructor Injection** và thực hiện khởi tạo / lắp ghép (wiring) tập trung tại `Main.java`.
- *(Ngoại lệ: Khi người dùng yêu cầu rõ một bài không cần áp dụng SOLID thì vẫn giữ tách package `service` và `repository`, nhưng không cần tạo thêm các tầng interface/DI.)*

## 3. Cấu trúc thư mục & Quy ước viết code
- Tổ chức chuẩn **9 package** bên trong `src/`:
  - `constants`: `Constants.java` (hằng số), `Message.java` (toàn bộ chuỗi hiển thị, menu, thông báo lỗi) — không hardcode magic number/string.
  - `dto`: `*RequestDTO.java`, `*ResponseDTO.java` truyền dữ liệu giữa các tầng.
  - `model`: các lớp thực thể (Entity).
  - `repository`: interface `I*Repository.java` và lớp `*Repository.java` lưu trữ/CRUD dữ liệu.
  - `service`: interface `I*Service.java` và lớp `*Service.java` xử lý toàn bộ logic nghiệp vụ.
  - `view`: interface `I*View.java` và lớp `*View.java` hiển thị console.
  - `controller`: lớp nhận input (`Scanner`) và điều phối (`*Controller.java`).
  - `utils`: `Validation.java` kiểm tra dữ liệu đầu vào.
  - `main`: `Main.java` chỉ khởi tạo các dependency (wiring), tạo Controller và gọi `run()`.
- Các lớp tiện ích/hằng số (`Constants`, `Message`, `Validation`) khai báo `public final class` với constructor `private`.
- Viết **comment tiếng Việt ngắn gọn, đơn giản, dễ hiểu** giải thích vai trò từng lớp và từng hàm chính.
- Khi đề bài có mục Menu (*Expectation of User interface*), dựng đầy đủ vòng lặp Menu và xử lý an toàn khi chọn chức năng hiển thị trước khi nhập dữ liệu.
