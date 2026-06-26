package otherpack;
import mypack.DemoProtected;

public class SubClass extends DemoProtected {
    public void accessProtected() {
        System.out.println(message);   // ✅ allowed (subclass)
        showMessage();                 // ✅ allowed (subclass)
    }
}