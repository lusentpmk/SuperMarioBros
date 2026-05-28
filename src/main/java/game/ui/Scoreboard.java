package game.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.List;


import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import javax.swing.JScrollPane;

import javax.swing.JScrollPane;

import javax.swing.JScrollPane;

import javax.swing.JScrollPane;

import javax.swing.JScrollPane;

import javax.swing.JScrollPane;

import javax.swing.JScrollPane;

import javax.swing.JScrollPane;

import javax.swing.JTable;

import game.entities.Player;

public class Scoreboard {

    public static void show(Object rankingObject) {
        if (!(rankingObject instanceof List)) {
            return;
        }
        @SuppressWarnings("unchecked")
        List<Player> ranking = (List<Player>) rankingObject;
        String[] columnNames = {"Rank", "Player", "Score", "Status"};
        String[][] data = new String[ranking.size()][4];
        for (int i = 0; i < ranking.size(); i++) {
            Player player = ranking.get(i);
            data[i][0] = String.valueOf(i + 1);
            data[i][1] = player.getUsername();
            data[i][2] = String.valueOf(player.getScore());
            data[i][3] = player.isFinished() ? "Finished" : "Dead";
        }
        JTable table = new JTable(data, columnNames);
        JFrame frame = new JFrame("Final Ranking");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(new Dimension(400, 300));
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel("Game Over - Rankings"), BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}