package btvn;

import java.util.List;
import java.util.function.Supplier;

public class Ex4 {
    public static void main(String[] args) {
        List<User> users = List.of(new User(), new User());

        users.stream().map(User::getUsername).forEach(System.out::println);

        Supplier<User> userSupplier = User::new;
        User newUser = userSupplier.get();
        System.out.println(newUser.getUsername());
    }
}
