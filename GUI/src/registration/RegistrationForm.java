
package registration ;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class RegistrationForm extends JFrame implements ActionListener 
{
    JTextField t1, t2, t3;
    JComboBox c1;
    JRadioButton r1, r2, r3;
    JCheckBox ch1, ch2, ch3, ch4;
    JButton b1;

    RegistrationForm()
    {

        setTitle("FILL FORM BELOW");
       
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel();
        p.setLayout(new GridLayout(7, 2, 10, 10));

        JLabel l1 = new JLabel("Name:");
        t1 = new JTextField();

        JLabel l2 = new JLabel("Email:");
        t2 = new JTextField();

        JLabel l3 = new JLabel("Address:");
        t3 = new JTextField();

        JLabel l4 = new JLabel("Country:");
        String country[] = {
            "Nepal", "India", "China", "Others"
        };
        c1 = new JComboBox(country);

        JLabel l5 = new JLabel("Gender:");

        JPanel gender = new JPanel();

        r1 = new JRadioButton("Male");
        r2 = new JRadioButton("Female");
        r3 = new JRadioButton("Others");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        bg.add(r3);

        gender.add(r1);
        gender.add(r2);
        gender.add(r3);

        JLabel l6 = new JLabel("Subjects:");

        JPanel subject = new JPanel();

        ch1 = new JCheckBox("C");
        ch2 = new JCheckBox("C++");
        ch3 = new JCheckBox("DSA");
        ch4 = new JCheckBox("Java");

        subject.add(ch1);
        subject.add(ch2);
        subject.add(ch3);
        subject.add(ch4);

        b1 = new JButton("Registration");

        // Event Handling
        b1.addActionListener(this);

        p.add(l1);
        p.add(t1);

        p.add(l2);
        p.add(t2);

        p.add(l3);
        p.add(t3);

        p.add(l4);
        p.add(c1);

        p.add(l5);
        p.add(gender);

        p.add(l6);
        p.add(subject);

        p.add(new JLabel(""));
        p.add(b1);

        add(p);
        JLabel title = new JLabel("REGISTRATION FORM", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 14));

        add(title, BorderLayout.NORTH);   // heading at the top
        add(p, BorderLayout.CENTER);      // form below it
        setVisible(true);
    }

    // Event Handling Method
    @Override
    public void actionPerformed(ActionEvent e) 
    {

        String name = t1.getText();
        String email = t2.getText();
        String address = t3.getText();
        String country = c1.getSelectedItem().toString();

        String gender = "";

        if (r1.isSelected()) {
            gender = "Male";
        }
        else if (r2.isSelected()) {
            gender = "Female";
        }
        else if (r3.isSelected()) {
            gender = "Others";
        }

        String subjects = "";

        if (ch1.isSelected())
            subjects += "C ";

        if (ch2.isSelected())
            subjects += "C++ ";

        if (ch3.isSelected())
            subjects += "DSA ";

        if (ch4.isSelected())
            subjects += "Java ";

        JOptionPane.showMessageDialog(this,
            "Registration Successful!\n"
            + "Name: " + name + "\n"
            + "Email: " + email + "\n"
            + "Address: " + address + "\n"
            + "Country: " + country + "\n"
            + "Gender: " + gender + "\n"
            + "Subjects: " + subjects
        );
    }

    public static void main(String[] args)
    {
        new RegistrationForm();
    }
}

   

