package javaapplication5;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculation extends JFrame
{
    JLabel f_lbl, s_lbl, r_lbl;
    JTextField f_txt, s_txt, r_txt;
    JButton add_btn, sub_btn;

    Calculation()
    {
        setSize(400, 500);
        setTitle("Calculation");
        setLayout(null);

        f_lbl = new JLabel("First Number");
        f_lbl.setBounds(20, 50, 120, 30);
        add(f_lbl);

        f_txt = new JTextField();
        f_txt.setBounds(150, 50, 180, 30);
        add(f_txt);

        s_lbl = new JLabel("Second Number");
        s_lbl.setBounds(20, 120, 120, 30);
        add(s_lbl);

        s_txt = new JTextField();
        s_txt.setBounds(150, 120, 180, 30);
        add(s_txt);

        add_btn = new JButton("Addition");
        add_btn.setBounds(20, 200, 140, 40);
        add(add_btn);

        sub_btn = new JButton("Subtraction");
        sub_btn.setBounds(180, 200, 180, 40);
        add(sub_btn);

        r_lbl = new JLabel("Result");
        r_lbl.setBounds(20, 280, 120, 30);
        add(r_lbl);

        r_txt = new JTextField();
        r_txt.setBounds(150, 280, 180, 30);
        add(r_txt);

        // Addition
        add_btn.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                int a = Integer.parseInt(f_txt.getText());
                int b = Integer.parseInt(s_txt.getText());

                int c = a + b;

                r_txt.setText(String.valueOf(c));
            }
        });

        // Subtraction
        sub_btn.addActionListener(new ActionListener()
        {
            public void actionPerformed(ActionEvent e)
            {
                int a = Integer.parseInt(f_txt.getText());
                int b = Integer.parseInt(s_txt.getText());

                int c = a - b;

                r_txt.setText(String.valueOf(c));
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args)
    {
        new Calculation();
    }
}