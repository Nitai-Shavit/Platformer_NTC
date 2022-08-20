package utilz;

import entities.Player;
import gamestates.Playing;
import world.GameMap;
import world.MapManager;

import java.awt.geom.Rectangle2D;

import static main.Game.TILE_SIZE;

public class Methods {
    public static boolean canMoveHere(float x, float y, float width, float height, int mapid) {
        GameMap gameMap = MapManager.getMapbyId(mapid);
        if (!gameMap.isTileSolid(x, y))
            if (!gameMap.isTileSolid(x, y + height / 2))
                if (!gameMap.isTileSolid(x, y + height))
                    if (!gameMap.isTileSolid(x + width, y))
                        if (!gameMap.isTileSolid(x + width, y + height / 2))
                            return !gameMap.isTileSolid(x + width, y + height);
        return false;
    }

    //Checks if entity is on ground
    public static boolean isOnGround(Rectangle2D.Float hitbox, int mapid) {
        GameMap gameMap = MapManager.getMapbyId(mapid);
        boolean blockLeft = gameMap.isTileSolid(hitbox.x, hitbox.y + hitbox.height + 1);
        boolean blockRight = gameMap.isTileSolid(hitbox.x + hitbox.width, hitbox.y + hitbox.height + 1);
        return (blockLeft || blockRight);
    }


    public static float getEntityYposRoofFloor(Rectangle2D.Float hitbox, float dy) {
        int currentTile = (int) ((hitbox.y) / TILE_SIZE);
        int tileYPos = currentTile * TILE_SIZE;
        if (dy >= 0) {
            //Floor Collision
            int yOffset = (int) (TILE_SIZE - hitbox.height % TILE_SIZE);
            return tileYPos + yOffset - 1;
        } else {
            //Ceiling Collision
            return tileYPos;
        }

    }

    public static void checkCloseToBorder(Player player, Playing playing) {
        int playerX = (int) (player.getHitBox().getX());
        int diffX = playerX - playing.getXMapOffset();
        if (diffX > Constants.MapConstants.RIGHT_BORDER) {
            playing.addXMapOffset(diffX - Constants.MapConstants.RIGHT_BORDER);
        } else if (diffX < Constants.MapConstants.LEFT_BORDER) {
            playing.addXMapOffset(diffX - Constants.MapConstants.LEFT_BORDER);
        }
        if (playing.getXMapOffset() > playing.getCurrentMap().getMaxMapOffsetX()) {
            playing.addXMapOffset(playing.getCurrentMap().getMaxMapOffsetX() - playing.getXMapOffset());
        } else if (playing.getXMapOffset() < 0) {
            playing.addXMapOffset(-playing.getXMapOffset());
        }

        int playerY = (int) (player.getHitBox().getX());
        int diffY = playerY - playing.getYMapOffset();
        if (diffY > Constants.MapConstants.BOTTOM_BORDER)
            playing.addYMapOffset(diffY - Constants.MapConstants.BOTTOM_BORDER);
        else if (diffY < Constants.MapConstants.TOP_BORDER)
            playing.addYMapOffset(diffY - Constants.MapConstants.BOTTOM_BORDER);
        if (playing.getYMapOffset() > playing.getCurrentMap().getMaxMapOffsetY())
            playing.addYMapOffset(playing.getCurrentMap().getMaxMapOffsetY() - playing.getYMapOffset());
        else if (playing.getYMapOffset() < 0)
            playing.addYMapOffset(-playing.getYMapOffset());
    }

    public static float getEntityXPosNextToWall(Rectangle2D.Float hitbox, float dx) {
        int currentTile = (int) ((hitbox.x + (hitbox.width / 2)) / TILE_SIZE);
        int tileXPos = currentTile * TILE_SIZE;
        if (dx > 0) {
            //Right Collision
            int xOffset = (int) (TILE_SIZE - hitbox.width);
            return tileXPos + xOffset + (((int) (hitbox.width / TILE_SIZE)) * TILE_SIZE) - 1;
        } else {
            //Left Collision
            return tileXPos;
        }
    }

    public static int bool2int(boolean bool) {
        return bool ? 1 : 0;
    }

}
