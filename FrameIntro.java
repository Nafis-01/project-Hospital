// import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FrameIntro extends JFrame implements ActionListener {
    JButton next;

    public FrameIntro() {
        setTitle("Hospital Management System");
        setSize(800, 450);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon bg = new ImageIcon("background.jpg");
        JLabel background = new JLabel(bg);
        background.setBounds(0, 0, 800, 450);
        add(background);

        JLabel title = new JLabel("AIUB Hospital Management System");
        title.setFont(new Font("Calibri", Font.PLAIN, 24));
        title.setBounds(220, 80, 400, 40);
        background.add(title);

        JLabel subtitle = new JLabel("A Java Project From G");
        subtitle.setFont(new Font("Calibri", Font.PLAIN, 18));
        subtitle.setBounds(270, 130, 300, 30);
        background.add(subtitle);

        JLabel name = new JLabel("Prepared by: Shariar , Ahnmed ");
        name.setFont(new Font("Calibri", Font.PLAIN, 14));
        name.setBounds(300, 180, 300, 20);
        background.add(name);

        JLabel roll = new JLabel("ID No: 23-53445-3 ,24-59646-3");
        roll.setFont(new Font("Calibri", Font.PLAIN, 14));
        roll.setBounds(300, 210, 300, 20);
        background.add(roll);

        next = new JButton("Continue");
        next.setBounds(340, 280, 120, 40);
        next.addActionListener(this);
        background.add(next);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == next) {
            new SecondFrame();
            dispose();
        }
    }
}
