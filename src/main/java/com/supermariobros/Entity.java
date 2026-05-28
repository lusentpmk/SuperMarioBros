package com.supermariobros;

import javafx.scene.canvas.GraphicsContext;

public abstract class Entity {

    protected double x;
    protected double y;
    protected double width;
    protected double height;
    protected double velocityX;
    protected double velocityY;
    protected boolean onGround;

    public Entity(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.velocityX = 0;
        this.velocityY = 0;
        this.onGround = false;
    }

    public abstract void update(double deltaTime, GameWorld world);

    public abstract void render(GraphicsContext gc);

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getVelocityX() { return velocityX; }
    public double getVelocityY() { return velocityY; }
    public boolean isOnGround() { return onGround; }

    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }
    public void setVelocityX(double velocityX) { this.velocityX = velocityX; }
    public void setVelocityY(double velocityY) { this.velocityY = velocityY; }
    public void setOnGround(boolean onGround) { this.onGround = onGround; }

    public boolean collidesWith(Entity other) {
        return x < other.x + other.width &&
               x + width > other.x &&
               y < other.y + other.height &&
               y + height > other.y;
    }

    public boolean collidesWith(double rectX, double rectY, double rectWidth, double rectHeight) {
        return x < rectX + rectWidth &&
               x + width > rectX &&
               y < rectY + rectHeight &&
               y + height > rectY;
    }
}