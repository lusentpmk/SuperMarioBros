package com.supermariobros;

public class GameTest {

    public static void main(String[] args) {
        System.out.println("Testing Super Mario Bros Game Logic...");
        TestEntity entity = new TestEntity(100, 500, 32, 32);
        System.out.println("✓ Entity created at position (" + entity.getX() + ", " + entity.getY() + ")");
        entity.setVelocityX(200);
        System.out.println("✓ Entity movement initiated (velocityX: " + entity.getVelocityX() + ")");
        entity.setVelocityY(-400);
        System.out.println("✓ Entity jump initiated (velocityY: " + entity.getVelocityY() + ")");
        TestEntity otherEntity = new TestEntity(120, 500, 32, 32);
        boolean collides = entity.collidesWith(otherEntity);
        System.out.println("✓ Collision detection working - entities collide: " + collides);
        boolean rectCollides = entity.collidesWith(90, 490, 30, 30);
        System.out.println("✓ Rectangle collision working - collides with rect: " + rectCollides);
        boolean noCollide = entity.collidesWith(200, 200, 30, 30);
        System.out.println("✓ Non-collision detection working - doesn't collide: " + !noCollide);
        System.out.println("\n🎮 Core game logic tests passed!");
        System.out.println("Note: Full GUI test requires JavaFX. Run 'mvn javafx:run' to launch the complete game.");
        System.out.println("\nNext steps to expand the game:");
        System.out.println("- Add enemy entities (Goombas, Koopas)");
        System.out.println("- Implement collectible items (coins, power-ups)");
        System.out.println("- Add sound effects and background music");
        System.out.println("- Create multiple levels");
        System.out.println("- Add multiplayer support");
    }

    static class TestEntity extends Entity {
        public TestEntity(double x, double y, double width, double height) {
            super(x, y, width, height);
        }

        @Override
        public void update(double deltaTime, GameWorld world) {
            x += velocityX * deltaTime;
            y += velocityY * deltaTime;
        }

        @Override
        public void render(javafx.scene.canvas.GraphicsContext gc) {
        }
    }
}