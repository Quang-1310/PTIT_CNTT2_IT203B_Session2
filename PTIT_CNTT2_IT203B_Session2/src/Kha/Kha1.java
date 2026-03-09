package Kha;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Kha1 {
    public static void main(String[] args) {
        User us1 = new User("Quang", "Admin");
        // Kiểm tra xem một User có phải là Admin hay không (trả về true/false).
        Predicate<User> isAdmin = us -> us.getRole().equals("Admin");
        System.out.println(isAdmin.test(us1));
        // Chuyển đổi một đối tượng User thành một chuỗi String chứa thông tin username.
        Function<User, String> toText = user -> user.getName();
        System.out.println("Name: " + toText.apply(us1));
        // In thông tin chi tiết của User ra màn hình Console.
        Consumer<User> print = us -> System.out.println(us);
        print.accept(us1);
        // Khởi tạo một đối tượng User mới với các giá trị mặc định.
        Supplier<User> newUser = () -> new User("Hung", "Develop");
        System.out.println(newUser.get());
    }
}
