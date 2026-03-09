package Gioi;

@FunctionalInterface
public interface Authenticatable {
    void getPassword();

    default boolean isAuthenticated(String password){
        if(password.isBlank()){
            return true;
        }
        return false;
    }

    static String encrypt(String rawPassword){
        return rawPassword;
    }
}
