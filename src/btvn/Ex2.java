package btvn;

public class Ex2 {
    public static void main(String[] args) {
        PasswordValidator validator = password -> password.length() >= 8;
        System.out.println(validator.isValid("abc"));
        System.out.println(validator.isValid("abc12311"));
    }
}
