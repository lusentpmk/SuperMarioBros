package game.network;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;

import game.core.Difficulty;
import game.core.GameState;

public class GameServer {

    private final int port;
    private final List<ClientConnection> connections = new CopyOnWriteArrayList<>();
    private final GameState state;
    private volatile boolean running;
    private final CountDownLatch readyLatch = new CountDownLatch(1);
    private volatile Exception startupException;

    public GameServer(int port) {
        this.port = port;
        this.state = new GameState(Difficulty.NORMAL);
    }

    public void setDifficulty(Difficulty difficulty) {
        state.setDifficulty(difficulty);
    }

    public void start() {
        running = true;
        new Thread(this::acceptLoop, "GameServer-Accept").start();
        try {
            readyLatch.await();
            if (startupException != null) {
                throw new RuntimeException("Server failed to start", startupException);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Server startup interrupted", e);
        }
        new Thread(this::updateLoop, "GameServer-Update").start();
    }

    private void acceptLoop() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            readyLatch.countDown();
            while (running) {
                Socket socket = serverSocket.accept();
                if (connections.size() >= 4) {
                    socket.close();
                    continue;
                }
                ClientConnection connection = new ClientConnection(socket, this);
                connections.add(connection);
                connection.start();
            }
        } catch (IOException e) {
            startupException = e;
            readyLatch.countDown();
            running = false;
        }
    }

    private void updateLoop() {
        while (running) {
            state.update(0.05);
            broadcastState();
            if (state.isGameOver()) {
                broadcastGameOver();
                running = false;
            }
            try {
                Thread.sleep(50);
            } catch (InterruptedException ignored) {
            }
        }
    }

    public synchronized int registerPlayer(String username) {
        if (state.getPlayers().size() >= 4) {
            return -1;
        }
        int playerId = state.nextPlayerId();
        state.addPlayer(username, playerId);
        return playerId;
    }

    public void broadcastState() {
        NetworkMessage message = NetworkMessage.stateUpdate(state.copyForClient());
        for (ClientConnection connection : connections) {
            connection.send(message);
        }
    }

    public void broadcastGameOver() {
        NetworkMessage message = NetworkMessage.gameOver(state.getRanking());
        for (ClientConnection connection : connections) {
            connection.send(message);
        }
    }

    public synchronized GameState getStateSnapshot() {
        return state.copyForClient();
    }

    public void handleInput(int playerId, boolean left, boolean right, boolean jump) {
        state.updateInput(playerId, left, right, jump);
    }

    public void removeConnection(ClientConnection connection) {
        connections.remove(connection);
        state.removePlayer(connection.getPlayerId());
    }
}