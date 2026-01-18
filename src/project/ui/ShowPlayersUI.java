package project.ui;
import project.model.*;
import javax.swing.*;
import java.util.ArrayList;

public class ShowPlayersUI extends JFrame {
    public ShowPlayersUI(FootballTeam team) {
        setTitle("عرض اللاعبين");
        setSize(400, 400);

        JTextArea area = new JTextArea();
        ArrayList<String> players = team.getAllPlayers();

        if (players.isEmpty()) {
            area.setText("لا يوجد لاعبين");
        } else {
            for (String p : players)
                area.append(p + "\n");
        }

        add(new JScrollPane(area));
        setVisible(true);
    }

}


