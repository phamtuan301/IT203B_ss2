package btvn;
@FunctionalInterface
public interface PasswordValidator {
    boolean isValid(String password);
}
