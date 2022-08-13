package inputs;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import main.Game;
import main.GamePanel;

public class KeyboardInputs implements KeyListener {
    private GamePanel gamePanel;

    public KeyboardInputs(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
                gamePanel.player.addMomentumY(-2);
                break;
            case KeyEvent.VK_A:
                gamePanel.player.addMomentumX(-2);
                break;
            case KeyEvent.VK_S:
                gamePanel.player.addMomentumY(2);
                break;
            case KeyEvent.VK_D:
                gamePanel.player.addMomentumX(2);
                break;
            case KeyEvent.VK_SPACE:
                System.out.println("You pressed Space");
                break;

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}

