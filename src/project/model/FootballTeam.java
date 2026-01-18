package project.model;

import java.util.ArrayList;


public class FootballTeam {
    Node head;

    public void addPlayer(Player p) {
        Node newNode = new Node(p);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public ArrayList<String> getAllPlayers() {
        ArrayList<String> list = new ArrayList<>();
        Node temp = head;

        while (temp != null) {
            Player p = temp.player;
            list.add(p.name + " | رقم: " + p.number + " | " + p.position + " | عمر: " + p.age);
            temp = temp.next;
        }

        return list;
    }

    public Player searchPlayer(String number) {
        Node temp = head;

        while (temp != null) {
            if (temp.player.number.equals(number)) {
                return temp.player;
            }
            temp = temp.next;
        }

        return null;
    }

    public boolean deletePlayer(String number) {
        Node temp = head;
        Node prev = null;

        while (temp != null) {
            if (temp.player.number.equals(number)) {
                if (prev == null)
                    head = temp.next;
                else
                    prev.next = temp.next;

                return true;
            }
            prev = temp;
            temp = temp.next;
        }
        return false;
    }
}

