package com.supermariobros;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Player extends Entity {

    private static final double MOVE_SPEED = 200.0;
    private static final double JUMP_FORCE = -400.0;
    private static final double GRAVITY = 800.0;
    private static final double MAX_FALL_SPEED = 600.0;

    private boolean facingRight = true;

    public Player(double x, double y) {
        super(x, y, 32, 32);
    }

    @Override
    public void update(double deltaTime, GameWorld world) {
        boolean wasOnGround = onGround;
        if (!wasOnGround) {
            velocityY += GRAVITY * deltaTime;
            if (velocityY > MAX_FALL_SPEED) {
                velocityY = MAX_FALL_SPEED;
            }
        }
        x += velocityX * deltaTime;
        y += velocityY * deltaTime;
        onGround = false;
        checkPlatformCollisions(world);
        if (x < 0) x = 0;
        if (x + width > world.getWidth()) x = world.getWidth() - width;
    }

    private void checkPlatformCollisions(GameWorld world) {
        for (Platform platform : world.getPlatforms()) {
            if (platform.collidesWith(x, y, width, height)) {
                if (velocityY > 0 && y < platform.getY()) {
                    y = platform.getY() - height;
                    velocityY = 0;
                    onGround = true;
                } else if (velocityY < 0 && y > platform.getY()) {
                    y = platform.getY() + platform.getHeight();
                    velocityY = 0;
                } else if (velocityX > 0 && x < platform.getX()) {
                    x = platform.getX() - width;
                    velocityX = 0;
                } else if (velocityX < 0 && x > platform.getX()) {
                    x = platform.getX() + platform.getWidth();
                    velocityX = 0;
                }
            }
        }
    }

    public void moveLeft() {
        velocityX = -MOVE_SPEED;
        facingRight = false;
    }

    public void moveRight() {
        velocityX = MOVE_SPEED;
        facingRight = true;
    }

    public void jump() {
        if (onGround) {
            velocityY = JUMP_FORCE;
            onGround = false;
        }
    }

    public void stopMoving() {
        velocityX = 0;
    }

    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.RED);
        gc.fillRect(x, y, width, height);
        gc.setFill(Color.WHITE);
        if (facingRight) {
            gc.fillOval(x + 20, y + 8, 6, 6);
            gc.fillOval(x + 20, y + 18, 6, 6);
        } else {
            gc.fillOval(x + 6, y + 8, 6, 6);
            gc.fillOval(x + 6, y + 18, 6, 6);
        }
    }
}