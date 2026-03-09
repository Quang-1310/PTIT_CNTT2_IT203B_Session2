package functional;

public class MainFunctional {
    public static void main(String[] args) {
        // Lambda: là cú pháp viết gọn của 1 method
        IFunctional lb = (a, b) -> {return a + b;};
        lb.save(1,2);
    }
}
