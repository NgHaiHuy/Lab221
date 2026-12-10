# Java / LAB211 MVC + Service/Repository + SOLID Coding Rules

Khi viết, sửa hoặc gợi ý code cho các bài tập Java / LAB211 (bao gồm repo `~/Lab/Lab221`), luôn tuân thủ nghiêm ngặt các quy tắc sau:

## 1. Phân tách trách nhiệm theo kiến trúc MVC + Service / Repository (Bắt buộc)
- **Main (`main/Main.java`):**
  - Là **nơi duy nhất** khởi tạo `Scanner`, đọc dữ liệu từ bàn phím và điều khiển luồng chính / vòng lặp Menu.
  - Thực hiện khởi tạo và lắp ghép các tầng (wiring / Dependency Injection: `Repository` → `Service` → `Controller`, và khởi tạo `View`).
  - Là **nơi duy nhất gọi `utils.Validation`** để kiểm tra dữ liệu đầu vào ngay sau khi đọc `Scanner` (nếu sai thì bắt `Exception`, in lỗi và cho nhập lại), sau đó đóng gói dữ liệu hợp lệ vào `*RequestDTO` để truyền sang `Controller`.
  - Nhận kết quả (`*ResponseDTO`, `List<*ResponseDTO>`, giá trị trả về...) từ `Controller` rồi **truyền sang `View` để hiển thị**.
  - Không chứa biến `static` (có thể viết hàm phụ `static`), không chứa logic tính toán nghiệp vụ.
- **View (`view/I*View.java`, `view/*View.java`):**
  - **TUYỆT ĐỐI KHÔNG nhận input** (không import/khai báo `Scanner`, không đọc `System.in`, không viết hàm `input*()` trong View).
  - View **chỉ** đảm nhiệm thao tác **output / display**: nhận dữ liệu kết quả từ `Main` qua `setResponseDTO(...)` (hoặc tham số cần in) và hiển thị ra console (`display()`, `displayMessage()`...).
- **Controller (`controller/*Controller.java`):**
  - **TUYỆT ĐỐI KHÔNG in ra bất cứ gì:** không dùng `System.out`, **không giữ/import `View`**, không gọi `view.display()` hay `view.displayMessage()`.
  - **TUYỆT ĐỐI KHÔNG nhận input từ bàn phím** (không dùng `Scanner`, không đọc `System.in`) và **TUYỆT ĐỐI KHÔNG gọi `utils.Validation`**.
  - Chỉ nhận `*RequestDTO` (hoặc lời gọi điều phối) từ `Main`, gọi **`Service`** xử lý, và **trả về `*ResponseDTO` / kết quả** cho `Main`.
  - Không chứa logic tính toán nghiệp vụ và không gọi trực tiếp `Repository`.
- **Service (`service/I*Service.java`, `service/*Service.java`):**
  - **KHÔNG gọi `utils.Validation`** (dữ liệu đầu vào đã được validate tại `Main`).
  - Chứa **toàn bộ logic nghiệp vụ / thuật toán** (tính toán, sắp xếp, đếm, tìm kiếm nâng cao, kiểm tra trạng thái kho dữ liệu rỗng/trùng lặp/trùng lịch...).
  - **Luồng xử lý dữ liệu bắt buộc:** nhận `*RequestDTO` → **lưu dữ liệu gốc từ request vào `Repository` trước** → **lấy dữ liệu từ `Repository` ra để thực hiện tính toán** → trả về `*ResponseDTO`.
  - Không dùng `Scanner` và không gọi `System.out`.
- **Repository (`repository/I*Repository.java`, `repository/*Repository.java`):**
  - Chứa cấu trúc lưu trữ dữ liệu (`List`, `Map`, mảng...) và các thao tác truy xuất / CRUD cơ bản (`save`, `saveAll`, `find`, `findAll`, `findById`, `update`, `delete`, `clear`, `isEmpty`...).
  - Không chứa logic nghiệp vụ phức tạp, không dùng `Scanner` và không gọi `System.out`.
- **Model (`model/*.java`):**
  - Chỉ chứa các lớp thực thể (Entity) lưu dữ liệu gốc: thuộc tính, constructor, getter/setter, `toString()`.
  - Không chứa dữ liệu tính toán dư thừa (derived data), không chứa logic nghiệp vụ/CRUD, không dùng `Scanner`, không gọi `System.out`, không dùng `static`.
- **Validation (`utils/Validation.java`):**
  - Tập trung toàn bộ logic kiểm tra hợp lệ dữ liệu đầu vào (chuỗi rỗng, ép kiểu số, kiểm tra miền giá trị, ngày tháng, lương dương...) bằng các hàm `static` trong `public final class Validation` có constructor `private`.
  - Chỉ được gọi tại **`Main`** khi nhập liệu. Không dùng `Scanner` và không gọi `System.out`.

## 2. Áp dụng nguyên lý SOLID (Mặc định cho các bài Java)
- **S (Single Responsibility):** Mỗi lớp chỉ đảm nhận đúng 1 trách nhiệm duy nhất theo từng tầng (`Main`, `Controller`, `View`, `Service`, `Repository`, `Model`, `Validation`).
- **O (Open/Closed):** Thiết kế thông qua interface để dễ mở rộng thêm cách xử lý hoặc cách lưu trữ mới mà không phải sửa code cũ đang chạy.
- **L (Liskov Substitution):** Mọi lớp implement (`*Service`, `*Repository`, `*View`) đều có thể thay thế hoàn toàn cho interface tương ứng mà không làm thay đổi hành vi mong đợi.
- **I (Interface Segregation):** Giữ các interface nhỏ, gọn, đúng chức năng của từng tầng (`I*Service`, `I*Repository`, `I*View`), không ép lớp implement những hàm không cần dùng.
- **D (Dependency Inversion):** Các lớp cấp cao (`Controller`, `Service`) phụ thuộc vào **interface** thay vì lớp cụ thể; truyền dependency qua **Constructor Injection** và thực hiện khởi tạo / lắp ghép (wiring) tập trung tại `Main.java`.
- *(Ngoại lệ: Khi người dùng yêu cầu rõ một bài không cần áp dụng SOLID thì vẫn giữ tách package `service` và `repository`, nhưng không cần tạo thêm các tầng interface/DI.)*

## 3. Cấu trúc thư mục & Quy ước viết code
- Tổ chức chuẩn **9 package** bên trong `src/`:
  - `constants`: `Constants.java` (hằng số, enum), `Message.java` (toàn bộ chuỗi hiển thị, menu, thông báo lỗi) — không hardcode magic number/string.
  - `dto`: `*RequestDTO.java`, `*ResponseDTO.java` truyền dữ liệu giữa các tầng.
  - `model`: các lớp thực thể (Entity).
  - `repository`: interface `I*Repository.java` và lớp `*Repository.java` lưu trữ/CRUD dữ liệu.
  - `service`: interface `I*Service.java` và lớp `*Service.java` lưu/đọc qua `Repository` và xử lý toàn bộ logic nghiệp vụ (không gọi `Validation`).
  - `view`: interface `I*View.java` và lớp `*View.java` hiển thị kết quả ra console (được gọi từ `Main`).
  - `controller`: lớp điều phối nhận `*RequestDTO` từ `Main`, gọi `Service` và **trả `*ResponseDTO`/kết quả về `Main`** (`*Controller.java`) — **không `Scanner`, không `Validation`, không `System.out`, không gọi `View`**.
  - `utils`: `Validation.java` chứa toàn bộ hàm kiểm tra dữ liệu đầu vào (chỉ gọi tại `Main`).
  - `main`: `Main.java` thực hiện wiring, giữ `Scanner`, chạy luồng/Menu, gọi `Validation` kiểm tra input, tạo `*RequestDTO`, gọi `Controller`, nhận `*ResponseDTO` và gọi `View` hiển thị.
- Chỉ được gọi `System.out` trong **`View`** (in dữ liệu kết quả/thông báo) và **`Main`** (in menu, lời nhắc nhập và lỗi bắt từ `try/catch`).
- Các lớp tiện ích/hằng số (`Constants`, `Message`, `Validation`) khai báo `public final class` với constructor `private`.
- Viết **comment tiếng Việt ngắn gọn, đơn giản, dễ hiểu** giải thích vai trò từng lớp và từng hàm chính.
- Khi đề bài có mục Menu (*Expectation of User interface*), dựng đầy đủ vòng lặp Menu và xử lý an toàn khi chọn chức năng hiển thị trước khi nhập dữ liệu.
