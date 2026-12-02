package model;

import constants.Constants;
import constants.Message;

// Lớp thực thể đại diện cho thông tin của một người (Person)
public class Person {

    // Các thuộc tính cơ bản theo đề bài
    private String name;
    private String address;
    private double salary;

    // Constructor không tham số
    public Person() {
    }

    // Constructor có tham số
    public Person(String name, String address, double salary) {
        this.name = name;
        this.address = address;
        this.salary = salary;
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

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Trả về chuỗi hiển thị thông tin Person theo đúng định dạng đề bài
    @Override
    public String toString() {
        return Message.DISPLAY_PERSON_HEADER + Constants.NEW_LINE
                + Message.LABEL_NAME + name + Constants.NEW_LINE
                + Message.LABEL_ADDRESS + address + Constants.NEW_LINE
                + Message.LABEL_SALARY + salary;
    }
}
