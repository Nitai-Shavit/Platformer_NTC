package utilz;

import world.GameMap;

import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import static main.Game.*;

public class Methods {
    public static boolean canMoveHere(float x, float y, float width, float height, GameMap gameMap) {
        if (!gameMap.isTileSolid(x, y))
            if (!gameMap.isTileSolid(x, y + height / 2))
                if (!gameMap.isTileSolid(x, y + height))
                    if (!gameMap.isTileSolid(x + width, y))
                        if (!gameMap.isTileSolid(x + width, y + height / 2))
                            if (!gameMap.isTileSolid(x + width, y + height))
                                return true;
        return false;
    }

    //Checks if entity is on ground
    public static boolean isOnGround(Rectangle2D.Float hitbox, GameMap gameMap) {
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

    public static float getEntityXPosNextToWall(Rectangle2D.Float hitbox, float dx) {
        int currentTile = (int) ((hitbox.x+ (hitbox.width/2)) / TILE_SIZE);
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

    public static void flip(BufferedImage image) {
        for (int i = 0; i < image.getWidth(); i++)
            for (int j = 0; j < image.getHeight() / 2; j++) {
                int tmp = image.getRGB(i, j);
                image.setRGB(i, j, image.getRGB(i, image.getHeight() - j - 1));
                image.setRGB(i, image.getHeight() - j - 1, tmp);
            }
    }

}
