package project;
import project.model.*;
import project.ui.*;

import javax.swing.*;

public class MainUI {


    public static void main(String[] args) {
        FootballTeam team = new FootballTeam();

        JFrame frame = new JFrame("إدارة فريق كرة القدم");
        frame.setSize(300, 300);
        frame.setLayout(null);

        JButton add = new JButton("إضافة لاعب");
        add.setBounds(70, 40, 150, 30);
        frame.add(add);

        JButton show = new JButton("عرض اللاعبين");
        show.setBounds(70, 80, 150, 30);
        frame.add(show);

        JButton edit = new JButton("تعديل لاعب");
        edit.setBounds(70, 120, 150, 30);
        frame.add(edit);

        JButton delete = new JButton("حذف لاعب");
        delete.setBounds(70, 160, 150, 30);
        frame.add(delete);

        JButton exit = new JButton("خروج");
        exit.setBounds(70, 200, 150, 30);
        frame.add(exit);

        add.addActionListener(e -> new AddPlayerUI(team));
        show.addActionListener(e -> new ShowPlayersUI(team));
        edit.addActionListener(e -> new EditPlayerUI(team));
        delete.addActionListener(e -> new DeletePlayerUI(team));
        exit.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
