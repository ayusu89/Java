
package layout_exampless;
import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.FlowLayout; // abstract window toolkit


public class FlowLayoutExample 
{
    JFrame frame;
    // JButton b1,b2,b3,b4,b5,b6,b7,b8;
      JButton b[] = new JButton[8];
    FlowLayoutExample()
    {
        frame = new JFrame ("FlowLayout Example");
        frame.setSize(400,400);
        try
        {
            for (int i =0 ; i<8 ; i++)
             {
          b[i+1]=new JButton ("Button"+(i+1));
          frame.add(b[i+1]);
            }
        }
         catch(ArrayIndexOutOfBoundsException ae)
            {
              System.out.println(ae.getMessage());
            }
        
        
        frame.setLayout(new FlowLayout(FlowLayout.RIGHT,30,40));
        frame.setVisible(true);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        new FlowLayoutExample ();
        // TODO code application logic here
    }
    
}
