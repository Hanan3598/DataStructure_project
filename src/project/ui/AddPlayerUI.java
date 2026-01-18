package project.ui;
import project.model.*;
import javax.swing.*;

public class AddPlayerUI extends JFrame {
    public AddPlayerUI(FootballTeam team) {
        setTitle("إضافة لاعب");
        setSize(300, 300);
        setLayout(null);


        JLabel l1 = new JLabel("اسم اللاعب:");
        l1.setBounds(20, 20, 100, 30);
        add(l1);

        JTextField name = new JTextField();
        name.setBounds(120, 20, 120, 30);
        add(name);

        JLabel l2 = new JLabel("رقم اللاعب:");
        l2.setBounds(20, 60, 100, 30);
        add(l2);

        JTextField number = new JTextField();
        number.setBounds(120, 60, 120, 30);
        add(number);

        JLabel l3 = new JLabel("المركز:");
        l3.setBounds(20, 100, 100, 30);
        add(l3);

        JTextField position = new JTextField();
        position.setBounds(120, 100, 120, 30);
        add(position);

        JLabel l4 = new JLabel("العمر:");
        l4.setBounds(20, 140, 100, 30);
        add(l4);

        JTextField age = new JTextField();
        age.setBounds(120, 140, 120, 30);
        add(age);

        JButton save = new JButton("إضافة");
        save.setBounds(90, 200, 100, 30);
        add(save);

        save.addActionListener(e -> {
            Player p = new Player(name.getText(), number.getText(), position.getText(), age.getText());
            team.addPlayer(p);
            JOptionPane.showMessageDialog(null, "تم إضافة اللاعب");
            dispose();
        });

        setVisible(true);
    }
}

