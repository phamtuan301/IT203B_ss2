package btvn;

public interface AdminActions {
    default void logActivity(String activity) {
        System.out.println("admin"+activity);
    }
}
