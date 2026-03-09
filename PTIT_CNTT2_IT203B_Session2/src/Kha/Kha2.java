package Kha;

public class Kha2 {
    public static void main(String[] args) {
        PasswordValidator isValid = (password) -> password.length() >= 8;
        System.out.println(isValid.isValid("12345678"));
        System.out.println(isValid.isValid("1234"));
    }
}
