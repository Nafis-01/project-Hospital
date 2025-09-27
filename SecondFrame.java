// import java.lang.*; 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SecondFrame extends JFrame implements ActionListener {
    JButton addPatient, addDoctor, back;

    public SecondFrame() {
        setTitle("Main Menu");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon bg = new ImageIcon("background2.jpg");
        JLabel background = new JLabel(bg);
        background.setBounds(0, 0, 800, 450);
        setContentPane(background);
        setLayout(null);

        addPatient = new JButton("Add Patient");
        addPatient.setBounds(300, 100, 200, 40);
        addPatient.addActionListener(this);
        background.add(addPatient);

        addDoctor = new JButton("Add Doctor");
        addDoctor.setBounds(300, 160, 200, 40);
        addDoctor.addActionListener(this);
        background.add(addDoctor);

        back = new JButton("Back");
        back.setBounds(300, 220, 200, 40);
        back.addActionListener(this);
        background.add(back);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addPatient) {
            new PatientFrame();
        } else if (e.getSource() == addDoctor) {
            new DoctorFrame();
        } else if (e.getSource() == back) {
            new FrameIntro();
            dispose();
        }
    }
}
