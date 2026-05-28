package game.network;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import game.core.Difficulty;

public class NetworkMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    public enum MessageType {
        JOIN,
        JOIN_ACCEPTED,
        START_GAME,
        INPUT_UPDATE,
        STATE_UPDATE,
        GAME_OVER,
        DIFFICULTY_SELECTION,
        PING
    }

    public MessageType type;
    public int playerId;
    public String username;
    public String serverIp;
    public Difficulty difficulty;
    public Map<String, Object> payload = new HashMap<>();

    public NetworkMessage(MessageType type) {
        this.type = type;
    }

    public static NetworkMessage join(String username) {
        NetworkMessage message = new NetworkMessage(MessageType.JOIN);
        message.username = username;
        return message;
    }

    public static NetworkMessage joinAccepted(int playerId) {
        NetworkMessage message = new NetworkMessage(MessageType.JOIN_ACCEPTED);
        message.playerId = playerId;
        return message;
    }

    public static NetworkMessage startGame() {
        return new NetworkMessage(MessageType.START_GAME);
    }

    public static NetworkMessage difficultySelection(Difficulty difficulty) {
        NetworkMessage message = new NetworkMessage(MessageType.DIFFICULTY_SELECTION);
        message.difficulty = difficulty;
        return message;
    }

    public static NetworkMessage inputUpdate(int playerId, boolean left, boolean right, boolean jump) {
        NetworkMessage message = new NetworkMessage(MessageType.INPUT_UPDATE);
        message.playerId = playerId;
        message.payload.put("left", left);
        message.payload.put("right", right);
        message.payload.put("jump", jump);
        return message;
    }

    public static NetworkMessage stateUpdate(Object state) {
        NetworkMessage message = new NetworkMessage(MessageType.STATE_UPDATE);
        message.payload.put("state", state);
        return message;
    }

    public static NetworkMessage gameOver(Object ranking) {
        NetworkMessage message = new NetworkMessage(MessageType.GAME_OVER);
        message.payload.put("ranking", ranking);
        return message;
    }
}