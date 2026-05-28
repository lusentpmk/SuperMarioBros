package game.ui;

import javax.swing.JOptionPane;

import game.core.Difficulty;

public class DifficultyMenu {

    public static Difficulty chooseDifficulty() {
        Object[] options = {"Easy", "Normal", "Hardcore"};
        int choice = JOptionPane.showOptionDialog(null, "Choose game difficulty", "Host Difficulty", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[1]);
        if (choice == 0) {
            return Difficulty.EASY;
        }
        if (choice == 2) {
            return Difficulty.HARDCORE;
        }
        return Difficulty.NORMAL;
    }
}