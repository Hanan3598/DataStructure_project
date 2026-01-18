package project.ui;
import project.model.*;
import javax.swing.*;

public class DeletePlayerUI extends JFrame {
    public DeletePlayerUI(FootballTeam team) {
        setTitle("حذف لاعب");
        setSize(300, 200);
        setLayout(null);


        JLabel l1 = new JLabel("رقم اللاعب:");
        l1.setBounds(20, 20, 100, 30);
        add(l1);

        JTextField number = new JTextField();
        number.setBounds(120, 20, 120, 30);
        add(number);

        JButton delete = new JButton("حذف");
        delete.setBounds(90, 80, 100, 30);
        add(delete);

        delete.addActionListener(e -> {
            if (team.deletePlayer(number.getText()))
                JOptionPane.showMessageDialog(null, "تم حذف اللاعب");
            else
                JOptionPane.showMessageDialog(null, "اللاعب غير موجود");

            dispose();
        });

        setVisible(true);
    }
}

