package game.entities;

import java.awt.Color;










import game.world.Level;

public class Player extends Entity {

    private static final double MOVE_SPEED = 180.0;
    private static final double JUMP_FORCE = -320.0;
    private static final double GRAVITY = 800.0;
    private static final double MAX_FALL_SPEED = 600.0;

    private final String username;
    private final int playerId;
    private final Color color;
    private boolean left;
    private boolean right;
    private boolean jump;
    private boolean onGround;
    private boolean alive = true;
    private boolean finished;
    private int score;

    public Player(String username, int playerId, double x, double y) {
        super(x, y, 36, 48);
        this.username = username;
        this.playerId = playerId;
        this.color = new Color(30 + playerId * 40, 90 + playerId * 30, 150 + playerId * 20);
    }

    public void update(double deltaTime, Level level) {
        if (!alive || finished) {
            return;
        }
        if (left) {
            velocityX = -MOVE_SPEED;
        } else if (right) {
            velocityX = MOVE_SPEED;
        } else {
            velocityX = 0;
        }
        if (jump && onGround) {
            velocityY = JUMP_FORCE;
            onGround = false;
        }
        velocityY += GRAVITY * deltaTime;
        if (velocityY > MAX_FALL_SPEED) {
            velocityY = MAX_FALL_SPEED;
        }
        x += velocityX * deltaTime;
        y += velocityY * deltaTime;
        if (level.checkPlatformCollision(this)) {
            onGround = true;
            velocityY = 0;
        }
        if (x < 0) {
            x = 0;
        }
        if (x + width > level.getWidth()) {
            x = level.getWidth() - width;
        }
        if (y > level.getHeight()) {
            alive = false;
        }
    }

    public String getUsername() {
        return username;
    }

    public int getPlayerId() {
        return playerId;
    }

    public Color getColor() {
        return color;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isRight() {
        return right;
    }

    public boolean isJump() {
        return jump;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public void setRight(boolean right) {
        this.right = right;
    }

    public void setJump(boolean jump) {
        this.jump = jump;
    }

    public boolean isAlive() {
        return alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int amount) {
        score += amount;
    }
}