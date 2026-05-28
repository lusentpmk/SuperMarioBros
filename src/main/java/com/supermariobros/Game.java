package com.supermariobros;

import java.util.HashSet;
import java.util.Set;

import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

public class Game {

    private final int width;
    private final int height;
    private final Scene scene;
    private final Canvas canvas;
    private final GraphicsContext gc;
    private final Set<KeyCode> pressedKeys = new HashSet<>();

    private GameWorld gameWorld;
    private Player player;
    private AnimationTimer gameLoop;
    private int score;

    public Game(int width, int height) {
        this.width = width;
        this.height = height;
        this.canvas = new Canvas(width, height);
        this.gc = canvas.getGraphicsContext2D();
        StackPane root = new StackPane();
        root.getChildren().add(canvas);
        this.scene = new Scene(root, width, height);
        setupInputHandling();
        initializeGame();
    }

    private void setupInputHandling() {
        scene.setOnKeyPressed(event -> {
            pressedKeys.add(event.getCode());
            event.consume();
        });
        scene.setOnKeyReleased(event -> {
            pressedKeys.remove(event.getCode());
            event.consume();
        });
    }

    private void initializeGame() {
        gameWorld = new GameWorld(width, height);
        player = new Player(100, height - 100);
        gameWorld.addEntity(player);
        score = 0;
    }

    public void start() {
        gameLoop = new AnimationTimer() {
            private long lastUpdate = 0;

            @Override
            public void handle(long now) {
                if (lastUpdate == 0) {
                    lastUpdate = now;
                    return;
                }
                double deltaTime = (now - lastUpdate) / 1_000_000_000.0;
                lastUpdate = now;
                update(deltaTime);
                render();
            }
        };
        gameLoop.start();
    }

    private void update(double deltaTime) {
        processInput(deltaTime);
        gameWorld.update(deltaTime);
        score += gameWorld.collectCoins(player) * 10;
        if (player.getY() > height) {
            resetPlayer();
        }
    }

    private void processInput(double deltaTime) {
        boolean moved = false;
        if (pressedKeys.contains(KeyCode.LEFT) || pressedKeys.contains(KeyCode.A)) {
            player.moveLeft();
            moved = true;
        }
        if (pressedKeys.contains(KeyCode.RIGHT) || pressedKeys.contains(KeyCode.D)) {
            player.moveRight();
            moved = true;
        }
        if (!moved) {
            player.stopMoving();
        }
        if (pressedKeys.contains(KeyCode.SPACE) || pressedKeys.contains(KeyCode.UP) || pressedKeys.contains(KeyCode.W)) {
            player.jump();
        }
    }

    private void render() {
        gc.setFill(Color.SKYBLUE);
        gc.fillRect(0, 0, width, height);
        gameWorld.render(gc);
        gc.setFill(Color.BLACK);
        gc.fillText("Score: " + score, 16, 24);
    }

    public Scene getScene() {
        return scene;
    }

    private void resetPlayer() {
        player.setX(100);
        player.setY(height - 100);
        player.setVelocityX(0);
        player.setVelocityY(0);
        player.setOnGround(false);
    }

    public void stop() {
        if (gameLoop != null) {
            gameLoop.stop();
        }
    }
}