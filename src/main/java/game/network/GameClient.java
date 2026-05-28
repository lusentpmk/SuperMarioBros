package game.network;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import game.core.GameLoop;
import game.core.GamePanel;
import game.core.GameState;
import game.input.InputHandler;
import game.ui.Scoreboard;

public class GameClient extends JFrame {

    private final String username;
    private final String serverIp;
    private final int serverPort;
    private Socket socket;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private GameState state;
    private GamePanel gamePanel;
    private int playerId;
    private boolean left;
    private boolean right;
    private boolean jump;

    public GameClient(String username, String serverIp, int serverPort) {
        this.username = username;
        this.serverIp = serverIp;
        this.serverPort = serverPort;
        setTitle("Multiplayer Platformer - " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    public void connect() throws Exception {
        socket = new Socket(serverIp, serverPort);
        out = new ObjectOutputStream(socket.getOutputStream());
        out.flush();
        in = new ObjectInputStream(socket.getInputStream());
        send(NetworkMessage.join(username));
        new Thread(this::receiveLoop, "GameClient-Receive").start();
    }

    public void start() {
        SwingUtilities.invokeLater(() -> {
            gamePanel = new GamePanel(this);
            gamePanel.setFocusable(true);
            gamePanel.addKeyListener(new InputHandler(this));
            add(gamePanel);
            pack();
            setLocationRelativeTo(null);
            setVisible(true);
            gamePanel.requestFocusInWindow();
            new GameLoop(gamePanel).start();
        });
    }

    private void receiveLoop() {
        try {
            while (socket != null && !socket.isClosed()) {
                NetworkMessage message = (NetworkMessage) in.readObject();
                handleMessage(message);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleMessage(NetworkMessage message) {
        if (message == null) {
            return;
        }
        switch (message.type) {
            case JOIN_ACCEPTED:
                playerId = message.playerId;
                break;
            case STATE_UPDATE:
                state = (GameState) message.payload.get("state");
                break;
            case GAME_OVER:
                Object ranking = message.payload.get("ranking");
                Scoreboard.show(ranking);
                break;
            default:
                break;
        }
    }

    public void setInputState(boolean left, boolean right, boolean jump) {
        this.left = left;
        this.right = right;
        this.jump = jump;
        sendInput();
    }

    private void sendInput() {
        if (playerId <= 0) {
            return;
        }
        send(NetworkMessage.inputUpdate(playerId, left, right, jump));
    }

    public void send(NetworkMessage message) {
        try {
            if (out != null) {
                out.writeObject(message);
                out.flush();
            }
        } catch (Exception ignored) {
        }
    }

    public GameState getGameState() {
        return state;
    }

    public int getPlayerId() {
        return playerId;
    }

    public String getUsername() {
        return username;
    }
}