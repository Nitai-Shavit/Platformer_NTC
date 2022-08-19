package gamestates;

import entities.Player;
import world.MapManager;
import main.Game;
import world.TileManager;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class Playing extends State implements StateMethods {

    private MapManager mapManager;
    private Player player;
    private TileManager tileManager;

    public Playing(Game game) {
        super(game);
        initClasses();
    }

    // Initializes all needed classes and player.
    private void initClasses() {
        player = new Player(100, 100, 5, 120, 80, 1.5f);
        tileManager = new TileManager(game);
        mapManager = new MapManager(game);
        player.loadMap(mapManager.getCurrentMap());
    }

    public Player getPlayer() {
        return player;
    }


    public void windowFocusLost() {
        player.resetDirBooleans();
    }

    @Override
    public void update() {
//                for (Entity entity : entities) {
//                    entity.update();
//                }
        player.update();
    }

    @Override
    public void draw(Graphics g) {
        player.getMap().draw(g);
        player.render(g);
    }

    public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            player.setAttacking(true);
        }
    }

    public void mousePressed(MouseEvent e) {

    }

    public void mouseReleased(MouseEvent e) {

    }

    public void mouseMoved(MouseEvent e) {

    }

    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
                player.setLeft(true);
                break;
            case KeyEvent.VK_D:
                player.setRight(true);
                break;
            case KeyEvent.VK_SPACE:
                player.setJump(true);
                break;
            case KeyEvent.VK_ESCAPE:
                GameState.state = GameState.MENU;
        }
    }

    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {

            case KeyEvent.VK_A:
                player.setLeft(false);
                break;
            case KeyEvent.VK_D:
                player.setRight(false);
                break;
            case KeyEvent.VK_SPACE:
                player.setJump(false);
                break;

        }
    }
}
