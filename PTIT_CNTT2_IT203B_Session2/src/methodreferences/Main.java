package methodreferences;

import java.util.*;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Quang", "Hưng", "Sơn");

//        names.forEach(s -> System.out.println(s));
        names.forEach(Printer::print); // thay thế lambda expresstion

        // các cách sử dụng
        /*
        ClassName:: method
        objName:: method
        ClassName:: new (hàm tạo) tham chiếu của 1 constructor
         */

        // Biến đổi thành danh sách student
        List<Student> studentList = names.stream().map(Student::new).toList();

        studentList.stream().filter(student -> student.getName().contains("h")).forEach(System.out::println);

        Random rad = new Random();
        List<Integer> intergers = Stream.generate(() -> rad.nextInt(100)).limit(20).toList(); // supplier

        // foreach
        intergers.forEach(a -> System.out.println(a));  // consumer

        // filter
        intergers.stream().filter(a -> a % 3 == 0).forEach(interger -> System.out.println(interger)); // Predicate

        // map
        intergers.stream().map(a -> Math.pow(a,3)).forEach(a -> System.out.println(a)); // functions

        // reduce
        long total = intergers.stream().reduce(0, (a,b) -> a + b);
        System.out.println(total);
    }
}
