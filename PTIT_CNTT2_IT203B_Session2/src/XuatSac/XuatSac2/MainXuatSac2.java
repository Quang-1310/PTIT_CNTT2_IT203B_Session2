package XuatSac.XuatSac2;

import Kha.User;

public class MainXuatSac2 {
    public static void main(String[] args) {
        UserProcessor up = UserUtils::convertToUpperCase;

        User newUser = new User("Quang", "Admin");
        String result = up.process(newUser);
        System.out.println(result);
    }
}
