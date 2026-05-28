package game.ui;

import javax.swing.JOptionPane;

public class MainMenu {

    public static int showChoice() {
        Object[] options = {"Host", "Join"};
        int choice = JOptionPane.showOptionDialog(null, "Start as host or join a server?", "Main Menu", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        return choice;
    }
}