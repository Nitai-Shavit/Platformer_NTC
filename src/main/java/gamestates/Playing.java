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
import java.util.ArrayList;

public class Playing extends State implements StateMethods {

    private MapManager mapManager;
    private Player player;
    private CollisionHandler collisionHandler;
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
        collisionHandler = new CollisionHandler(this);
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
        checkCollisions(player);
        // Move entity.
        Movement.updateXPosition(entity);
        Movement.updateYPosition(entity);
    }


    private void addtocollidedtiles(ArrayList<Tile> collidedTiles, Tile collidedTile) {
        if (collidedTile.hasCollision()) { //Left Block Collision
            if (!collidedTiles.contains(collidedTile))
                collidedTiles.add(collidedTile);
        }
    }

    private void procCollisions(ArrayList<Tile> collidedTiles, Entity entity, int direction) {
        // Direction hit : Jumping : 0 , Running Right: 1 , Falling : 2 , Running left 3
        for (Tile collidedTile : collidedTiles) {
            for (Collision collision : collidedTile.getCollisions()) {
                switch (direction) {
                    case 0:
                        collisionHandler.collisionTop(collision, entity);
                        break;
                    case 1:
                        collisionHandler.collisionRight(collision, entity);
                        break;
                    case 2:
                        collisionHandler.collisionBottom(collision, entity);
                        break;
                    case 3:
                        collisionHandler.collisionLeft(collision, entity);
                        break;
                    default:
                        break;
                }
            }
        }
    }

    /**
     * Checks for collisions from every direction and adds to list of collisions.
     *
     * @param entity
     */
    private ArrayList<Tile> checkCollisions(Entity entity) {
        if (entity.getHitBox().x + entity.getDx() < 0 || entity.getHitBox().x + entity.getDx() + entity.getHitBox().width > map.getMap()[0].length * Game.TILE_SIZE ||
                entity.getHitBox().y + entity.getDy() < 0 || entity.getHitBox().y + entity.getDy() + entity.getHitBox().getHeight() > map.getMap().length * Game.TILE_SIZE) {
            player.getHitBox().x = 100;
            player.getHitBox().y = 100;
        }
        ArrayList<Tile> collidedTiles = new ArrayList<>();
        Tile collidedTile;
        if (entity.getDy() < 0) { // Check collision of Block Above.
            collidedTile = map.getTile((int) (entity.getHitBox().x), (int) (entity.getHitBox().y + entity.getDy())); // Left edge
            addtocollidedtiles(collidedTiles, collidedTile);
            collidedTile = map.getTile((int) (entity.getHitBox().x + entity.getHitBox().getWidth()), (int) (entity.getHitBox().y + entity.getDy())); // Right edge
            addtocollidedtiles(collidedTiles, collidedTile);
            procCollisions(collidedTiles, entity, 0);
            collidedTiles.clear();
        } else if (entity.getDy() > 0) {// Check for Collision below /  Standing on
            collidedTile = map.getTile((int) (entity.getHitBox().x), (int) (entity.getHitBox().y + entity.getHitBox().getHeight() + entity.getDy())); // Left edge
            addtocollidedtiles(collidedTiles, collidedTile);
            collidedTile = map.getTile((int) (entity.getHitBox().x + entity.getHitBox().getWidth()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight() + entity.getDy())); //Right edge
            addtocollidedtiles(collidedTiles, collidedTile);
            procCollisions(collidedTiles, entity, 2);
            collidedTiles.clear();
        }


        if (entity.getDx() < 0) {   //Check for collision while running left.
            collidedTile = map.getTile((int) (entity.getHitBox().x + entity.getDx()), (int) (entity.getHitBox().y)); // Top edge
            addtocollidedtiles(collidedTiles, collidedTile);
            collidedTile = map.getTile((int) (entity.getHitBox().x + entity.getDx()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight() / 2)); // middle edge
            addtocollidedtiles(collidedTiles, collidedTile);
            collidedTile = map.getTile((int) (entity.getHitBox().x + entity.getDx()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight())); // bottom edge
            procCollisions(collidedTiles, entity, 3);
            collidedTiles.clear();
            addtocollidedtiles(collidedTiles, collidedTile);
        } else if (entity.getDx() > 0) {// Check for collision while running right.
            collidedTile = map.getTile((int) (entity.getHitBox().x + entity.getHitBox().width + entity.getDx()), (int) (entity.getHitBox().y)); // Top edge
            addtocollidedtiles(collidedTiles, collidedTile);
            collidedTile = map.getTile((int) (entity.getHitBox().x + entity.getHitBox().width + entity.getDx()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight() / 2)); // middle edge
            addtocollidedtiles(collidedTiles, collidedTile);
            collidedTile = map.getTile((int) (entity.getHitBox().x + entity.getHitBox().width + entity.getDx()), (int) (entity.getHitBox().y + entity.getHitBox().getHeight())); // bottom edge
            addtocollidedtiles(collidedTiles, collidedTile);
            procCollisions(collidedTiles, entity, 1);
            collidedTiles.clear();
        }
        return new ArrayList<>();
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
