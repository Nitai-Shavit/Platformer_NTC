package gamestates;

import entities.Entity;
import entities.Player;
import main.CollisionHandler;
import main.Game;
import main.Movement;
import utilz.Constants;
import world.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class Playing extends State implements StateMethods {

    private MapManager mapManager;
    private Player player;
    private TileManager tileManager;
    private int xMapOffset, yMapOffset;
    private GameMap map;
    private Point mousePos;
    public static boolean DEBUG = false;


    public Playing(Game game) {
        super(game);
        initClasses();
    }

    // Initializes all needed classes and player.

    private void initClasses() {
        tileManager = new TileManager(game);
        mapManager = new MapManager(game);
        map = MapManager.getMapbyId(0);
        player = new Player(100, 100, 5, 120, 80, 1.5f);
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
        entityUpdate(player);
        if (checkPlayerInPortal()) {
            Portal portal = map.getClosePortal(player.getX(), player.getY());
            transferMap(portal.getxSpawn(), portal.getySpawn(), portal.getTransferMapId());
        }
    }

    private void entityUpdate(Entity entity) {
        entity.update();
        if (entity.isMoving()) {
            updateEntityPosition(entity);
            entity.setAirborne(!entityOnGround(entity));
        }
    }

    private void updateEntityPosition(Entity entity) {
        //Check for collisions and let them do their thing
        checkCollisions(entity);
        // Move entity.
        Movement.updateXPosition(entity);
        Movement.updateYPosition(entity);
//        System.out.println("("+entity.getHitBox().x+","+entity.getHitBox().y+")");
    }

    /**
     * Checks for collisions from every direction and activates said collision handler.
     *
     * @param entity
     */
    private void checkCollisions(Entity entity) {

        if (entity.getDy() < 0) {   //Check for collision Top
            if (map.hasCollision((int) (entity.getHitBox().x), (int) (entity.getHitBox().y + entity.getDy())) ||
                    map.hasCollision((int) (entity.getHitBox().x + entity.getHitBox().getWidth()), (int) (entity.getHitBox().y + entity.getDy()))) {
                CollisionHandler.SolidCollisionTop(entity);
//                System.out.println("FUCK MY HEAD");
            }
        } else if (entity.getDy() > 0) {    //Check for Collision Bottom
            if (map.hasCollision((int) (entity.getHitBox().x), (int) (entity.getHitBox().y + entity.getHitBox().getHeight() + entity.getDy())) ||
                    map.hasCollision((int) (entity.getHitBox().x + entity.getHitBox().getWidth()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight() + entity.getDy()))) {
                CollisionHandler.SolidCollisionBottom(entity);
//                System.out.println("FUCK MY LEGS");
            }
        }

        if (entity.getDx() < 0) {   //Check for Collision Left
            if (map.hasCollision((int) (entity.getHitBox().x + entity.getDx()), (int) (entity.getHitBox().y)) ||
                    map.hasCollision((int) (entity.getHitBox().x + entity.getDx()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight() / 2)) ||
                    map.hasCollision((int) (entity.getHitBox().x + entity.getDx()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight()))) {
//                System.out.println("FUCK MY LEFT SIDE");
                CollisionHandler.SolidCollisionLeft(entity);
                //Do Collisions from left
            }
        } else if (entity.getDx() > 0) {    //Check for collision Right
            if (map.hasCollision((int) (entity.getHitBox().x + entity.getHitBox().width + entity.getDx()), (int) (entity.getHitBox().y)) ||
                    map.hasCollision((int) (entity.getHitBox().x + entity.getHitBox().width + entity.getDx()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight() / 2)) ||
                    map.hasCollision((int) (entity.getHitBox().x + entity.getHitBox().width + entity.getDx()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight()))) {
                CollisionHandler.SolidCollisionRight(entity);
//                System.out.println("FUCK MY RIGHT SIDE");
                //Do collisions from right
            }
        }
    }

    public boolean entityOnGround(Entity entity) {
        boolean blockLeft = map.isTileSolid(entity.getHitBox().x, entity.getHitBox().y + entity.getHitBox().height + 1);
        boolean blockRight = map.isTileSolid(entity.getHitBox().x + entity.getHitBox().width, entity.getHitBox().y + entity.getHitBox().height + 1);
        return (blockLeft || blockRight);
    }

    private boolean checkPlayerInPortal() {
        float x = (float) player.getHitBox().getX();
        float y = (float) player.getHitBox().getY();
        float height = (float) player.getHitBox().getHeight();
        float width = (float) player.getHitBox().getWidth();
        if (!map.isTilePortal(player.getX(), player.getY()))
            if (!map.isTilePortal(x, y + height / 2))
                if (!map.isTilePortal(x, y + height))
                    if (!map.isTilePortal(x + width, y))
                        if (!map.isTilePortal(x + width, y + height / 2))
                            return map.isTilePortal(x + width, y + height);
        return true;
    }

    public void transferMap(int mapid, int xSpawn, int ySpawn) {
        this.map = MapManager.getMapbyId(mapid);
        player.setX(xSpawn);
        player.setY(ySpawn);
    }

    @Override
    public void draw(Graphics g) {
        checkCloseToBorder(player);
        map.draw(g, xMapOffset, yMapOffset);
        player.render(g, xMapOffset, yMapOffset);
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
        mousePos = new Point(e.getX(), e.getY());
    }

    public void checkCloseToBorder(Player player) {
        //Moves X Camera
        float diffX = player.getHitBox().x - xMapOffset;
        if (diffX > Constants.MapConstants.RIGHT_BORDER) {
            xMapOffset += diffX - Constants.MapConstants.RIGHT_BORDER;
        } else if (diffX < Constants.MapConstants.LEFT_BORDER) {
            xMapOffset += diffX - Constants.MapConstants.LEFT_BORDER;
        }
        if (xMapOffset > map.getMaxMapOffsetX()) {
            xMapOffset += map.getMaxMapOffsetX() - xMapOffset;
        } else if (xMapOffset < 0) {
            xMapOffset += -xMapOffset;
        }

        //Moves Y Camera
        float diffY = player.getHitBox().y - yMapOffset;
        if (diffY > Constants.MapConstants.BOTTOM_BORDER)
            yMapOffset += diffY - Constants.MapConstants.BOTTOM_BORDER;
        else if (diffY < Constants.MapConstants.TOP_BORDER)
            yMapOffset += diffY - Constants.MapConstants.BOTTOM_BORDER;
        if (yMapOffset > map.getMaxMapOffsetY())
            yMapOffset += map.getMaxMapOffsetY() - yMapOffset;
        else if (yMapOffset < 0)
            yMapOffset += -yMapOffset;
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
            case KeyEvent.VK_T:
                game.getPlaying().teleport();
                break;
            case KeyEvent.VK_F3:
                toggleDebug();
                break;


        }
    }

    private void toggleDebug() {
        DEBUG = !DEBUG;
    }

    private void teleport() {
        player.getHitBox().x = (float) (mousePos.getX() + xMapOffset - player.getHitBox().getWidth() / 2);
        player.getHitBox().y = (float) (mousePos.getY() + yMapOffset - player.getHitBox().getHeight());
        player.setAirborne(!entityOnGround(player));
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
        return map;
    }
}
