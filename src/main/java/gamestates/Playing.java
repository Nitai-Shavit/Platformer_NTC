package gamestates;

import entities.Player;
import main.Game;
import utilz.Methods;
import world.GameMap;
import world.MapManager;
import world.TileManager;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class Playing extends State implements StateMethods {

    private MapManager mapManager;
    private Player player;
    private TileManager tileManager;
    private int xMapOffset, yMapOffset;
    private GameMap currentMap;


    public Playing(Game game) {
        super(game);
        initClasses();
    }

    // Initializes all needed classes and player.
    private void initClasses() {
        tileManager = new TileManager(game);
        mapManager = new MapManager(game);
        player = new Player(100, 100, 5, 120, 80, 1.5f);
        currentMap = MapManager.getMapbyId(0);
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
        Methods.checkCloseToBorder(player,this);
        currentMap.draw(g,xMapOffset,yMapOffset);
        player.render(g,xMapOffset,yMapOffset);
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

    public int getXMapOffset() {
        return xMapOffset;
    }

    public int getYMapOffset() {
        return yMapOffset;
    }

    public void addXMapOffset(int addedValue) {
        this.xMapOffset += addedValue;
    }

    public void addYMapOffset(int addedValue) {
        this.yMapOffset += addedValue;
    }

    public GameMap getCurrentMap() {
        return currentMap;
    }

    public void setCurrentMap(GameMap currentMap) {
        this.currentMap = currentMap;
    }
}
