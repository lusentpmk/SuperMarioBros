package game.core;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import game.entities.Enemy;
import game.entities.Player;
import game.world.Level;
import game.world.LevelGenerator;

public class GameState implements Serializable {

    private static final long serialVersionUID = 1L;

    private Difficulty difficulty;
    private Level level;
    private final List<Player> players = new ArrayList<>();
    private boolean gameOver;
    private int nextId = 1;

    public GameState(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.level = LevelGenerator.generate(difficulty);
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.level = LevelGenerator.generate(difficulty);
    }

    public synchronized void addPlayer(String username, int playerId) {
        Player player = new Player(username, playerId, 100, level.getHeight() - 100);
        players.add(player);
    }

    public synchronized void removePlayer(int playerId) {
        players.removeIf(player -> player.getPlayerId() == playerId);
    }

    public synchronized List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public synchronized int nextPlayerId() {
        return nextId++;
    }

    public synchronized void updateInput(int playerId, boolean left, boolean right, boolean jump) {
        for (Player player : players) {
            if (player.getPlayerId() == playerId) {
                player.setLeft(left);
                player.setRight(right);
                player.setJump(jump);
            }
        }
    }

    public synchronized void update(double deltaTime) {
        for (Player player : players) {
            if (!player.isAlive() || player.isFinished()) {
                continue;
            }
            player.update(deltaTime, level);
            if (level.checkHazardCollision(player)) {
                player.setAlive(false);
            }
            int collected = level.collectCoins(player);
            player.addScore(collected * 10);
            if (level.checkFinish(player)) {
                player.setFinished(true);
                player.addScore(100);
            }
        }
        for (Enemy enemy : level.getEnemies()) {
            enemy.update(deltaTime, level);
        }
        if (players.isEmpty() || allPlayersDeadOrFinished()) {
            gameOver = true;
        }
    }

    public synchronized boolean allPlayersDeadOrFinished() {
        for (Player player : players) {
            if (player.isAlive() && !player.isFinished()) {
                return false;
            }
        }
        return true;
    }

    public synchronized boolean isGameOver() {
        return gameOver;
    }

    public synchronized List<Player> getRanking() {
        List<Player> sorted = new ArrayList<>(players);
        Collections.sort(sorted, Comparator.comparingInt(Player::getScore).reversed());
        return sorted;
    }

    public synchronized GameState copyForClient() {
        return this;
    }

    public Level getLevel() {
        return level;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }
}