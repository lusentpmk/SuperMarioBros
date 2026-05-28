package game.core;

public class GameLoop implements Runnable {

    private final GamePanel panel;
    private boolean running;

    public GameLoop(GamePanel panel) {
        this.panel = panel;
    }

    public void start() {
        if (!running) {
            running = true;
            new Thread(this, "GameLoop").start();
        }
    }

    @Override
    public void run() {
        while (running) {
            panel.repaint();
            try {
                Thread.sleep(16);
            } catch (InterruptedException ignored) {
            }
        }
    }

    public void stop() {
        running = false;
    }
}