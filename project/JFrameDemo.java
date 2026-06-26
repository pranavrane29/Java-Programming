import javax.swing.*;
import java.awt.Container;

class JFrameDemo extends JFrame
{
    public JFrameDemo()
    {
        Container ct = getContentPane();

        JLabel jl = new JLabel("Swing has pluggable look and feel");

        ct.add(jl);
    }

    public static void main(String ar[])
    {
        JFrameDemo fd = new JFrameDemo();

        fd.setTitle("Demonstrating JFrame Swing");
        fd.setSize(300, 300);
        fd.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fd.setVisible(true);
    }
} 
    

