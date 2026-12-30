
package GUI;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import java.awt.GridLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;


public class Gui extends JFrame 
{
  Gui()
  {
        setTitle("Registration Form");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel();
        p.setLayout(new GridLayout(7, 2, 10, 10));

        JLabel l1 = new JLabel("Name:");
        JTextField t1 = new JTextField();
        JLabel l2 = new JLabel("Email:");
        JTextField t2 = new JTextField();
        JLabel l3 = new JLabel("Address:");
        JTextField t3 = new JTextField();

        JLabel l4 = new JLabel("Country:");
        String[] country = {"Nepal", "India", "China", "Others"};
        JComboBox<String> c1 = new JComboBox<>(country);

        JLabel l5 = new JLabel("Gender:");
        JPanel gender = new JPanel(new FlowLayout());
        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");
        JRadioButton r3 = new JRadioButton("Others");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);

        gender.add(r1);
        gender.add(r2);
        gender.add(r3);

        JLabel l6 = new JLabel("Subjects:");
        JPanel subject = new JPanel(new FlowLayout());
        JCheckBox ch1 = new JCheckBox("C");
        JCheckBox ch2 = new JCheckBox("C++");
        JCheckBox ch3 = new JCheckBox("DSA");
        JCheckBox ch4 = new JCheckBox("Java");

        subject.add(ch1);
        subject.add(ch2);
        subject.add(ch3);
        subject.add(ch4);

        JButton b1 = new JButton("Register");

        // Event handling for Register button
        b1.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                System.out.println("Button clicked");
                JOptionPane.showMessageDialog(Gui.this, "Button clicked");
                String name = t1.getText().trim();
                String email = t2.getText().trim();

                // Email validation
                int at = email.indexOf("@");
                int dot = email.lastIndexOf(".");

                if (at <= 0 || dot <= at + 1 || email.endsWith(".")
                        || email.contains(" ")) 
                {
                    JOptionPane.showMessageDialog(null, "Invalid Email!");
                    return;
                }

                String g = "";
                if (r1.isSelected()) g = "Male";
                if (r2.isSelected()) g = "Female";
                if (r3.isSelected()) g = "Others";

                String s = "";
                if (ch1.isSelected()) s += "C ";
                if (ch2.isSelected()) s += "C++ ";
                if (ch3.isSelected()) s += "DSA ";
                if (ch4.isSelected()) s += "Java ";

                JOptionPane.showMessageDialog(null,
                        "Registration Successful!"
                        + "\nName: " + name
                        + "\nEmail: " + email
                        + "\nAddress: " + t3.getText()
                        + "\nCountry: " + c1.getSelectedItem()
                        + "\nGender: " + g
                        + "\nSubjects: " + s);
            }
        });

        p.add(l1);  p.add(t1);
        p.add(l2);  p.add(t2);
        p.add(l3);  p.add(t3);
        p.add(l4);  p.add(c1);
        p.add(l5);  p.add(gender);
        p.add(l6);  p.add(subject);
        p.add(new JLabel(""));
        p.add(b1);

        add(p);
        setVisible(true);
    }
 public static void main(String[] args)
 {
        new Gui();
 }
}

