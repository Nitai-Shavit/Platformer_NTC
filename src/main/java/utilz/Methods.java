package utilz;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import static main.Game.*;

public class Methods {
    public static boolean canMoveHere(float x, float y, float width, float height, int[][] levelData) {

        if (!isSolid(x, y, levelData)) //Top Left Corner
            if (!isSolid(x + width, y + height, levelData))// Bottom Right Corner
                if (!isSolid(x + width, y + (int) (height / 2), levelData))// Middle Right Corner
                    if (!isSolid(x, y + (int) (height / 2), levelData))// Middle left Corner
                        if (!isSolid(x + width, y, levelData)) // Top Right Corner
                            if (!isSolid(x, y + height, levelData)) // Bottom Left Corner
                            {
                                return true;
                            }
        return false;
    }

    //Checks if entity is on ground
    public static boolean isOnGround(Rectangle2D.Float hitbox, int[][] levelData) {
        boolean blockLeft = isSolid(hitbox.x, hitbox.y + hitbox.height + 1, levelData);
        boolean blockRight = isSolid(hitbox.x + hitbox.width, hitbox.y + hitbox.height + 1, levelData);
        return (blockLeft || blockRight);


    }

    private static boolean isSolid(float x, float y, int[][] levelData) {
        if (x < 0 || x >= TILES_IN_WIDTH * TILE_SIZE)
            return true;
        if (y < 0 || y >= TILES_IN_HEIGHT * TILE_SIZE)
            return true;
        float xIndex = x / TILE_SIZE;
        float yIndex = y / TILE_SIZE;

        int value = levelData[(int) yIndex][(int) xIndex];
        return value < 48;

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
        int currentTile = (int) (hitbox.x / TILE_SIZE);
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

    public static void flip(BufferedImage image)
    {
        for (int i=0;i<image.getWidth();i++)
            for (int j=0;j<image.getHeight()/2;j++)
            {
                int tmp = image.getRGB(i, j);
                image.setRGB(i, j, image.getRGB(i, image.getHeight()-j-1));
                image.setRGB(i, image.getHeight()-j-1, tmp);
            }
    }

}
