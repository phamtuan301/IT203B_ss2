package method_references;

import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // tham chieu cua mot phuong thuc

        // duyet qua mot danh sach ten hoc sinh va in ra man hinh
        List<String> names = List.of("John", "Jane", "Doe");
        Iterator<String> iterator = names.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        names.forEach(System.out::println); // thay the lambda

        // cach su dung
        // ClassName :: method
        // objectName :: method
        // ClassName :: new
    }
}
