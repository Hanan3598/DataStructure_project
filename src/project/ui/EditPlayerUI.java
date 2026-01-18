package project.ui;
import project.model.*;
import javax.swing.*;

public class EditPlayerUI extends JFrame {
    public EditPlayerUI(FootballTeam team) {
        setTitle("تعديل لاعب");
        setSize(300, 350);
        setLayout(null);


        JLabel l1 = new JLabel("رقم اللاعب:");
        l1.setBounds(20, 20, 100, 30);
        add(l1);

        JTextField number = new JTextField();
        number.setBounds(120, 20, 120, 30);
        add(number);

        JButton search = new JButton("بحث");
        search.setBounds(90, 70, 100, 30);
        add(search);

        search.addActionListener(e -> {
            Player p = team.searchPlayer(number.getText());

            if (p == null) {
                JOptionPane.showMessageDialog(null, "اللاعب غير موجود");
                return;
            }

            JTextField newName = new JTextField(p.name);
            newName.setBounds(120, 120, 120, 30);
            add(newName);

            JLabel l2 = new JLabel("اسم جديد:");
            l2.setBounds(20, 120, 100, 30);
            add(l2);

            JTextField newPosition = new JTextField(p.position);
            newPosition.setBounds(120, 160, 120, 30);
            add(newPosition);

            JLabel l3 = new JLabel("مركز جديد:");
            l3.setBounds(20, 160, 100, 30);
            add(l3);

            JTextField newAge = new JTextField(p.age);
            newAge.setBounds(120, 200, 120, 30);
            add(newAge);

            JLabel l4 = new JLabel("عمر جديد:");
            l4.setBounds(20, 200, 100, 30);
            add(l4);

            JButton save = new JButton("حفظ");
            save.setBounds(90, 250, 100, 30);
            add(save);

            save.addActionListener(ev -> {
                p.name = newName.getText();
                p.position = newPosition.getText();
                p.age = newAge.getText();

                JOptionPane.showMessageDialog(null, "تم تعديل اللاعب");
                dispose();
            });

            repaint();
        });

        setVisible(true);
    }
}

