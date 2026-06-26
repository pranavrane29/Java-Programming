import java.awt.*;

class TextFieldExample {
    public static void main(String args[]) {

        Frame f = new Frame("TextField Example");

        TextField t = new TextField();
        t.setBounds(100,100,150,30);

        f.add(t);

        f.setSize(10000,300);
        f.setLayout(null);
        f.setVisible(true);
    }
}