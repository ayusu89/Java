package layout_examples;
import java.awt.BorderLayout;
import java.awt.HeadlessException;
import javax.swing.JButton;
import javax.swing.JFrame;

public class BorderLayoutExample extends JFrame      
{
    JButton b1,b2,b3,b4,b5;
    public BorderLayoutExample()
    {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,400);
        setTitle("BorderLayout");
        setLayout(new BorderLayout());
        
        b1 = new JButton ("BTN 1 ");
        b2 = new JButton ("BTN 2 ");
        b3 = new JButton ("BTN 3 ");
        b4 = new JButton ("BTN 4 ");
        b5 = new JButton ("BTN 5 ");
        
        add(b1,BorderLayout.NORTH);
        add(b2,BorderLayout.SOUTH);
        add(b3,BorderLayout.EAST);
        add(b4,BorderLayout.WEST);
        add(b5,BorderLayout.CENTER);
        setVisible(true);
    }
    
    public static void main(String[] args)
    {
        // TODO code application logic here
        new BorderLayoutExample();
    }
    
}
