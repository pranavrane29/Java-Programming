package mypack;

public class TestDefault {
    public static void main(String[] args) {
        DemoDefault obj = new DemoDefault();

        // ✅ Allowed: same package
        System.out.println(obj.message);
        obj.showMessage();
    }
}