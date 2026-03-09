package functional;

public interface IColorable {
    String RED = "abc";
    void printColor(String color);

    // Java 8
    default void draw(){ // không bắt buộc lớp con phải ghì đè
        System.out.println("Tô màu");
    }

    static void erase(){ // thuộc về interface lớp con không kế thừa
        System.out.println("Xoá");
    }

    private void toStr(){ // chỉ truy cập được bên trong interface
        System.out.println("Java 9");
    }
}
