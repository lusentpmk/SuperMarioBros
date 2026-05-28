package com.supermariobros;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Coin extends Entity {

    public Coin(double x, double y) {
        super(x, y, 16, 16);
    }

    @Override
    public void update(double deltaTime, GameWorld world) {
    }

    @Override
    public void render(GraphicsContext gc) {
        gc.setFill(Color.GOLD);
        gc.fillOval(x, y, width, height);
        gc.setStroke(Color.ORANGE);
        gc.strokeOval(x, y, width, height);
    }
}