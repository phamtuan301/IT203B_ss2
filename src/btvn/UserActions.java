package btvn;

public interface UserActions {
    default void logActivity(String activity) {
        System.out.println("user"+activity);
    }
}
