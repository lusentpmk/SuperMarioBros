package com.supermariobros;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javafx.scene.canvas.GraphicsContext;

public class GameWorld {

    private final int width;
    private final int height;
    private final List<Entity> entities;
    private final List<Platform> platforms;

    public GameWorld(int width, int height) {
        this.width = width;
        this.height = height;
        this.entities = new ArrayList<>();
        this.platforms = new ArrayList<>();
        initializeLevel();
    }

    private void initializeLevel() {
        Platform ground = new Platform(0, height - 50, width, 50);
        platforms.add(ground);
        Platform platform1 = new Platform(200, height - 150, 100, 20);
        Platform platform2 = new Platform(400, height - 250, 100, 20);
        Platform platform3 = new Platform(600, height - 350, 100, 20);
        platforms.add(platform1);
        platforms.add(platform2);
        platforms.add(platform3);
        addCoin(220, height - 190);
        addCoin(420, height - 290);
        addCoin(620, height - 390);
    }

    private void addCoin(double x, double y) {
        entities.add(new Coin(x, y));
    }

    public void addEntity(Entity entity) {
        entities.add(entity);
    }

    public void removeEntity(Entity entity) {
        entities.remove(entity);
    }

    public void update(double deltaTime) {
        for (Entity entity : entities) {
            entity.update(deltaTime, this);
        }
    }

    public void render(GraphicsContext gc) {
        for (Platform platform : platforms) {
            platform.render(gc);
        }
        for (Entity entity : entities) {
            entity.render(gc);
        }
    }

    public List<Platform> getPlatforms() {
        return platforms;
    }

    public int collectCoins(Player player) {
        int collected = 0;
        Iterator<Entity> iterator = entities.iterator();
        while (iterator.hasNext()) {
            Entity entity = iterator.next();
            if (entity instanceof Coin && player.collidesWith(entity)) {
                iterator.remove();
                collected++;
            }
        }
        return collected;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean collidesWithPlatform(double x, double y, double width, double height) {
        for (Platform platform : platforms) {
            if (platform.collidesWith(x, y, width, height)) {
                return true;
            }
        }
        return false;
    }
}