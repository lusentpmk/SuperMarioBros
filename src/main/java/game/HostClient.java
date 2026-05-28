package game;

import javax.swing.JOptionPane;

import game.core.Difficulty;
import game.network.GameClient;
import game.network.GameServer;
import game.ui.DifficultyMenu;

public class HostClient {

    public static void main(String[] args) {
        try {
            GameServer server = new GameServer(5000);
            server.start();
            Difficulty difficulty = DifficultyMenu.chooseDifficulty();
            server.setDifficulty(difficulty);
            GameClient client = new GameClient("Host", "127.0.0.1", 5000);
            client.connect();
            client.start();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to start host client:\n" + e.getMessage(), "Startup Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}