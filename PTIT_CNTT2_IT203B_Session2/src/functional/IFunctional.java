package functional;

@FunctionalInterface // nếu không báo đỏ thì đây đúng là 1 functionalInterface
public interface IFunctional {
    // Khái niệm fuction interface: chỉ có duy nhất 1 method trừu tượng
    int save(int a, int b);
}
