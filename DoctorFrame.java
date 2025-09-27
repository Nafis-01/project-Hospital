// import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DoctorFrame extends JFrame implements ActionListener {
    JTextField tName, tDept, tContact;
    JButton save;

    public DoctorFrame() {
        setTitle("Add Doctor");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        ImageIcon bg = new ImageIcon("background3.jpg");
        JLabel background = new JLabel(bg);
        setContentPane(background);
        setLayout(null);

        JLabel l1 = new JLabel("Name:");
        l1.setBounds(200, 80, 100, 30);
        add(l1);
        tName = new JTextField();
        tName.setBounds(350, 80, 200, 30);
        add(tName);

        JLabel l2 = new JLabel("Department:");
        l2.setBounds(200, 130, 100, 30);
        add(l2);
        tDept = new JTextField();
        tDept.setBounds(350, 130, 200, 30);
        add(tDept);

        JLabel l3 = new JLabel("Contact:");
        l3.setBounds(200, 180, 100, 30);
        add(l3);
        tContact = new JTextField();
        tContact.setBounds(350, 180, 200, 30);
        add(tContact);

        save = new JButton("Save");
        save.setBounds(350, 250, 100, 40);
        save.addActionListener(this);
        add(save);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "Doctor Added Successfully!");
        dispose();
    }

    public static void main(String[] args) {
        new DoctorFrame();
    }
}
