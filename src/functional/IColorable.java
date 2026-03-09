package functional;

public interface IColorable {
    String RED = "abcxyz";
    void printColor(String color);

    default void drawColor() { // khong bat buoc lop con phao ghi de
        printColor("RED");
    }

    static void saw() { // thuoc ve interface, khong ke thua
        System.out.println("saw");
    }
    private void toStr() {
        printColor("RED");
    }
}
