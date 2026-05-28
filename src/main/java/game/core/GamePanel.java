package game.core;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JPanel;

import game.entities.Collectible;
import game.entities.Hazard;
import game.entities.Platform;
import game.entities.Player;
import game.network.GameClient;

public class GamePanel extends JPanel {

    private final GameClient client;

    public GamePanel(GameClient client) {
        this.client = client;
        setPreferredSize(new Dimension(1200, 600));
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        GameState state = client.getGameState();
        if (state == null) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Connecting to server...", 420, 300);
            return;
        }
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, getWidth(), getHeight());
        drawLevel(g, state);
        drawPlayers(g, state);
        drawHud(g, state);
    }

    private void drawLevel(Graphics g, GameState state) {
        for (Platform platform : state.getLevel().getPlatforms()) {
            g.setColor(Color.DARK_GRAY);
            g.fillRect((int) platform.getX(), (int) platform.getY(), (int) platform.getWidth(), (int) platform.getHeight());
        }
        for (Collectible coin : state.getLevel().getCollectibles()) {
            g.setColor(Color.YELLOW);
            g.fillOval((int) coin.getX(), (int) coin.getY(), (int) coin.getWidth(), (int) coin.getHeight());
        }
        for (Hazard hazard : state.getLevel().getHazards()) {
            g.setColor(Color.RED);
            g.fillRect((int) hazard.getX(), (int) hazard.getY(), (int) hazard.getWidth(), (int) hazard.getHeight());
        }
        for (game.entities.Enemy enemy : state.getLevel().getEnemies()) {
            g.setColor(Color.MAGENTA);
            g.fillRect((int) enemy.getX(), (int) enemy.getY(), (int) enemy.getWidth(), (int) enemy.getHeight());
        }
    }

    private void drawPlayers(Graphics g, GameState state) {
        for (Player player : state.getPlayers()) {
            if (!player.isAlive()) {
                continue;
            }
            g.setColor(player.getColor());
            g.fillRect((int) player.getX(), (int) player.getY(), (int) player.getWidth(), (int) player.getHeight());
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 12));
            g.drawString(player.getUsername(), (int) player.getX(), (int) player.getY() - 6);
        }
    }

    private void drawHud(Graphics g, GameState state) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Difficulty: " + state.getDifficulty(), 10, 20);
        g.drawString("Players: " + state.getPlayers().size() + "/4", 10, 40);
    }
}