// import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PatientFrame extends JFrame implements ActionListener {
    JTextField tName, tAge, tGender, tDisease;
    JButton save;

    public PatientFrame() {
        setTitle("Add Patient");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ImageIcon bg = new ImageIcon("background2.jpg");
        JLabel background = new JLabel(bg);
        setContentPane(background);
        setLayout(null);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(200, 80, 100, 30);
        add(l1);
        tName = new JTextField();
        tName.setBounds(350, 80, 200, 30);
        add(tName);

        JLabel l2 = new JLabel("Age:");
        l2.setBounds(200, 130, 100, 30);
        add(l2);
        tAge = new JTextField();
        tAge.setBounds(350, 130, 200, 30);
        add(tAge);

        JLabel l3 = new JLabel("Gender:");
        l3.setBounds(200, 180, 100, 30);
        add(l3);
        tGender = new JTextField();
        tGender.setBounds(350, 180, 200, 30);
        add(tGender);

        JLabel l4 = new JLabel("Disease:");
        l4.setBounds(200, 230, 100, 30);
        add(l4);
        tDisease = new JTextField();
        tDisease.setBounds(350, 230, 200, 30);
        add(tDisease);

        save = new JButton("Save");
        save.setBounds(350, 300, 100, 40);
        save.addActionListener(this);
        add(save);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Patient Added Successfully!");
        dispose();
    }

    public static void main(String[] args) {
        new PatientFrame();
    }
}
