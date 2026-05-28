package game.network;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientConnection {

    private final Socket socket;
    private final GameServer server;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private int playerId;

    public ClientConnection(Socket socket, GameServer server) {
        this.socket = socket;
        this.server = server;
    }

    public void start() {
        new Thread(this::run, "ClientConnection") .start();
    }

    private void run() {
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());
            while (!socket.isClosed()) {
                NetworkMessage message = (NetworkMessage) in.readObject();
                handleMessage(message);
            }
        } catch (Exception ignored) {
        } finally {
            close();
        }
    }

    private void handleMessage(NetworkMessage message) {
        if (message == null) {
            return;
        }
        switch (message.type) {
            case JOIN:
                playerId = server.registerPlayer(message.username);
                if (playerId >= 0) {
                    send(NetworkMessage.joinAccepted(playerId));
                    send(NetworkMessage.stateUpdate(server.getStateSnapshot()));
                }
                break;
            case INPUT_UPDATE:
                boolean left = Boolean.TRUE.equals(message.payload.get("left"));
                boolean right = Boolean.TRUE.equals(message.payload.get("right"));
                boolean jump = Boolean.TRUE.equals(message.payload.get("jump"));
                server.handleInput(message.playerId, left, right, jump);
                break;
            case DIFFICULTY_SELECTION:
                server.setDifficulty(message.difficulty);
                break;
            default:
                break;
        }
    }

    public void send(NetworkMessage message) {
        try {
            if (out != null) {
                out.writeObject(message);
                out.flush();
            }
        } catch (IOException ignored) {
        }
    }

    public int getPlayerId() {
        return playerId;
    }

    private void close() {
        server.removeConnection(this);
        try {
            socket.close();
        } catch (IOException ignored) {
        }
    }
}