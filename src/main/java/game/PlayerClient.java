package game;

import game.network.GameClient;
import game.ui.JoinMenu;

public class PlayerClient {

    public static void main(String[] args) throws Exception {
        JoinMenu.ConnectionData data = JoinMenu.showJoinDialog();
        if (data == null) {
            return;
        }
        GameClient client = new GameClient(data.username, data.serverIp, data.serverPort);
        client.connect();
        client.start();
    }
}