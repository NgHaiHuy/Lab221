package dto;

public class FibonacciRequestDTO {

    private int count;

    public FibonacciRequestDTO() {
    }

    public FibonacciRequestDTO(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
