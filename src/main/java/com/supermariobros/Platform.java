package com.supermariobros;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Platform {

    private final double x;
    private final double y;
    private final double width;
    private final double height;

    public Platform(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void render(GraphicsContext gc) {
        gc.setFill(Color.SADDLEBROWN);
        gc.fillRect(x, y, width, height);
        gc.setStroke(Color.rgb(101, 67, 33));
        gc.setLineWidth(2);
        gc.strokeRect(x, y, width, height);
    }

    public boolean collidesWith(double rectX, double rectY, double rectWidth, double rectHeight) {
        return x < rectX + rectWidth &&
               x + width > rectX &&
               y < rectY + rectHeight &&
               y + height > rectY;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
}