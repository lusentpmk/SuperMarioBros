package game.world;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import game.entities.Collectible;
import game.entities.Enemy;
import game.entities.Hazard;
import game.entities.Platform;
import game.entities.Player;

public class Level implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int width;
    private final int height;
    private final List<Platform> platforms;
    private final List<Collectible> collectibles;
    private final List<Hazard> hazards;
    private final List<Enemy> enemies;

    public Level(int width, int height) {
        this.width = width;
        this.height = height;
        this.platforms = new ArrayList<>();
        this.collectibles = new ArrayList<>();
        this.hazards = new ArrayList<>();
        this.enemies = new ArrayList<>();
    }

    public void addPlatform(Platform platform) {
        platforms.add(platform);
    }

    public void addCollectible(Collectible collectible) {
        collectibles.add(collectible);
    }

    public void addHazard(Hazard hazard) {
        hazards.add(hazard);
    }

    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }

    public List<Platform> getPlatforms() {
        return new ArrayList<>(platforms);
    }

    public List<Collectible> getCollectibles() {
        return new ArrayList<>(collectibles);
    }

    public List<Hazard> getHazards() {
        return new ArrayList<>(hazards);
    }

    public List<Enemy> getEnemies() {
        return new ArrayList<>(enemies);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean checkPlatformCollision(Player player) {
        boolean onPlatform = false;
        for (Platform platform : platforms) {
            if (player.collidesWith(platform)) {
                if (player.getVelocityY() > 0 && player.getY() + player.getHeight() <= platform.getY() + 20) {
                    player.setY(platform.getY() - player.getHeight());
                    player.setVelocityY(0);
                    onPlatform = true;
                }
            }
        }
        return onPlatform;
    }

    public int collectCoins(Player player) {
        int collected = 0;
        Iterator<Collectible> iterator = collectibles.iterator();
        while (iterator.hasNext()) {
            Collectible coin = iterator.next();
            if (coin.collidesWith(player)) {
                iterator.remove();
                collected++;
            }
        }
        return collected;
    }

    public boolean checkHazardCollision(Player player) {
        for (Hazard hazard : hazards) {
            if (hazard.collidesWith(player)) {
                return true;
            }
        }
        for (Enemy enemy : enemies) {
            if (enemy.collidesWith(player)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkFinish(Player player) {
        return player.getX() + player.getWidth() >= width - 40;
    }
}