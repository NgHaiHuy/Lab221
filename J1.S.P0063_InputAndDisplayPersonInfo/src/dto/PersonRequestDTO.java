package dto;

// Đối tượng đóng gói dữ liệu đầu vào truyền từ Main qua Controller sang Service
public class PersonRequestDTO {

    // Thông tin người dùng nhập từ bàn phím
    private String name;
    private String address;
    private String sSalary;

    // Constructor không tham số
    public PersonRequestDTO() {
    }

    // Constructor có tham số
    public PersonRequestDTO(String name, String address, String sSalary) {
        this.name = name;
        this.address = address;
        this.sSalary = sSalary;
    }

    // Getter và Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSSalary() {
        return sSalary;
    }

    public void setSSalary(String sSalary) {
        this.sSalary = sSalary;
    }
}
