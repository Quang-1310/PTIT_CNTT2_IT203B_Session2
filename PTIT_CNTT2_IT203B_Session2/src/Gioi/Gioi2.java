package Gioi;

import Kha.User;

import java.util.ArrayList;
import java.util.List;

public class Gioi2 {
    public static void main(String[] args) {
        List<User> listUser = new ArrayList<User>();
        User us1 = new User("Quang", "Admin");
        User us2 = new User("Hưng", "Developer");
        listUser.add(us1);
        listUser.add(us2);

        listUser.stream().map(User:: getName).forEach(System.out:: println);

        listUser.forEach(System.out:: println);

        UserInterface user = User::new;
        User us3 = user.create("Kha", "Tester");

    }
}
