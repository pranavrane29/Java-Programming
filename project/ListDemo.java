import java.awt.*;

class ListDemo extends Frame
{
    public ListDemo()
    {
        Font f1 = new Font("Arial", Font.BOLD, 15);
        Font f2 = new Font("Comic Sans MS", Font.BOLD | Font.ITALIC, 20);

        setLayout(new FlowLayout());

    
        List ls1 = new List(4,true);
        ls1.setFont(f1);

      
        List ls2 = new List(5, false);
        ls2.setFont(f2);

     
        ls1.add("India");
        ls1.add("China");
        ls1.add("Australia");
        ls1.add("America");

        
        ls2.add("Andhra Pradesh");
        ls2.add("Karnataka");
        ls2.add("Gujarat");
        ls2.add("Maharashtra");
        ls2.add("Bihar");
        ls2.add("J & K");

        add(ls1);
        add(ls2);
    }

    public static void main(String args[])
    {
        ListDemo fr = new ListDemo();
        fr.setSize(300, 300);
        fr.setTitle("Demonstrating ListBox");
        fr.setVisible(true);
    }
}