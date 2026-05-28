package game.input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import game.network.GameClient;

public class InputHandler implements KeyListener {

    private final GameClient client;
    private boolean left;
    private boolean right;
    private boolean jump;

    public InputHandler(GameClient client) {
        this.client = client;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                left = true;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                right = true;
                break;
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
            case KeyEvent.VK_SPACE:
                jump = true;
                break;
            default:
                break;
        }
        client.setInputState(left, right, jump);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                left = false;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                right = false;
                break;
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
            case KeyEvent.VK_SPACE:
                jump = false;
                break;
            default:
                break;
        }
        client.setInputState(left, right, jump);
    }
}