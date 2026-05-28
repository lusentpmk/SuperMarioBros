package game.world;

import game.core.Difficulty;
import game.entities.Collectible;
import game.entities.Enemy;
import game.entities.Hazard;
import game.entities.Platform;

public class LevelGenerator {

    public static Level generate(Difficulty difficulty) {
        Level level = new Level(1200, 600);
        level.addPlatform(new Platform(0, 560, 1200, 40));
        level.addPlatform(new Platform(200, 460, 160, 20));
        level.addPlatform(new Platform(420, 360, 140, 20));
        level.addPlatform(new Platform(650, 280, 160, 20));
        level.addPlatform(new Platform(920, 220, 140, 20));
        level.addCollectible(new Collectible(220, 420));
        level.addCollectible(new Collectible(450, 320));
        level.addCollectible(new Collectible(690, 240));
        if (difficulty == Difficulty.EASY) {
            level.addHazard(new Hazard(520, 540, 60, 20));
            level.addEnemy(new Enemy(300, 520, 40, 40, 60));
        } else if (difficulty == Difficulty.NORMAL) {
            level.addHazard(new Hazard(520, 540, 80, 20));
            level.addEnemy(new Enemy(300, 520, 40, 40, 80));
            level.addEnemy(new Enemy(780, 520, 40, 40, 100));
        } else {
            level.addHazard(new Hazard(320, 540, 100, 20));
            level.addHazard(new Hazard(760, 540, 120, 20));
            level.addHazard(new Hazard(540, 520, 80, 20));
            level.addEnemy(new Enemy(250, 520, 40, 40, 120));
            level.addEnemy(new Enemy(700, 520, 40, 40, 140));
            level.addEnemy(new Enemy(980, 200, 40, 40, 160));
            level.addCollectible(new Collectible(980, 180));
        }
        return level;
    }
}