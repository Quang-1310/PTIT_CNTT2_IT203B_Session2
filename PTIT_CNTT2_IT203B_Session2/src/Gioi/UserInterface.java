package Gioi;

import Kha.User;

@FunctionalInterface

public interface UserInterface {
    User create(String name, String role);
}
