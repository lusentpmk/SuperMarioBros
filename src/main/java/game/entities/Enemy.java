package game.entities;

import game.world.Level;

public class Enemy extends Entity {

    private double speed;

    public Enemy(double x, double y, double width, double height, double speed) {
        super(x, y, width, height);
        this.speed = speed;
    }

    public void update(double deltaTime, Level level) {
        x += speed * deltaTime;
        if (x < 0 || x + width > level.getWidth()) {
            speed = -speed;
        }
    }

    public void reverse() {
        speed = -speed;
    }
}