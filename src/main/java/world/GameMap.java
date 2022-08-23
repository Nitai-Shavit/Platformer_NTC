package world;

import gamestates.Playing;
import utilz.saveSerilizer.MapData;
import utilz.saveSerilizer.Size;
import utilz.saveSerilizer.TileAttr;

import java.awt.*;
import java.util.Map;

import static main.Game.*;

public class GameMap {
    private Tile[][] gameMap;

    private int maxTilesOffsetX, maxTilesOffsetY;
    private int maxMapOffsetX, maxMapOffsetY;

    public GameMap(MapData mapData) {
        readGameData(mapData);
        maxTilesOffsetX = gameMap[0].length - TILES_IN_WIDTH;
        maxTilesOffsetY = gameMap.length - TILES_IN_HEIGHT;
        maxMapOffsetX = maxTilesOffsetX * TILE_SIZE;
        maxMapOffsetY = maxTilesOffsetY * TILE_SIZE;
    }


    private void readGameData(MapData mapData) {
        Size size = mapData.size;
        this.gameMap = new Tile[size.height][size.width];
        for (int y = 0; y < size.height; y++) { // Initilazing the map as Dirt Border and air everywhere else
            for (int x = 0; x < size.width; x++) {
                if (y == 0 || x == 0 || y == size.height - 1 || x == size.width - 1)
                    this.gameMap[y][x] = TileManager.getTile(1);
                else
                    this.gameMap[y][x] = TileManager.getTile(0);
            }
        }
        for (Map.Entry<String, TileAttr> entry : mapData.tilesMap.entrySet()) { //  set changes into the map.
            if (entry.getKey().equals("size"))
                continue;
            entry.getValue().getLocations().forEach((point) -> {
                this.gameMap[point.y][point.x] = TileManager.getTile(entry.getValue().getTileId());
            });
        }
    }

    public boolean isTilePortal(float x, float y) {
        if ((int) (y / (TILE_SIZE)) < 0 || (int) (y / (TILE_SIZE)) >= gameMap.length || (int) (x / (TILE_SIZE)) < 0 || (int) (x / (TILE_SIZE)) >= gameMap[0].length)
            return false;
        return getTile(x, y).isPortal();

    }

    public Tile[][] getMap() {
        return gameMap;
    }

    public boolean isTileSolid(float x, float y) {
        return getTile(x, y).collisions.contains(Collision.SOLID);
    }

    public Tile getTile(float x, float y) {
        return gameMap[(int) (y / (TILE_SIZE))][(int) (x / (TILE_SIZE))];
    }

    /**
     * returns the first portal that is in 3x4 around the player.
     */
    public Portal getClosePortal(float x, float y) {
        for (int i = -1; i < 3; i++) {
            for (int j = -1; j < 2; j++) {
                if (isTilePortal(x + TILE_SIZE * j, y + TILE_SIZE * i)) {
                    return (Portal) getTile(x + TILE_SIZE * j, y + TILE_SIZE * i);
                }
            }
        }
        return null;
    }

    public void draw(Graphics g, int xMapOffset, int yMapOffset) {
        g.setColor(Color.darkGray);
        for (int yTile = Math.max(0, yMapOffset / TILE_SIZE); yTile < Math.min(gameMap.length, yMapOffset + GAME_HEIGHT / TILE_SIZE); yTile++) {
            for (int xTile = Math.max(0, xMapOffset / TILE_SIZE); xTile < Math.min(gameMap[0].length, xMapOffset + GAME_WIDTH / TILE_SIZE); xTile++) {
                g.drawImage(gameMap[yTile][xTile].getSprite(), TILE_SIZE * xTile - xMapOffset, TILE_SIZE * yTile - yMapOffset, TILE_SIZE, TILE_SIZE, null);
                //Debug Grid:
                if (Playing.DEBUG)
                g.drawRect(xTile * TILE_SIZE - xMapOffset, yTile * TILE_SIZE - yMapOffset, TILE_SIZE, TILE_SIZE);
            }
        }
    }

    public boolean hasCollision(int x, int y) {
        return gameMap[y / TILE_SIZE][x / TILE_SIZE].hasCollision();
    }

    public int getMaxMapOffsetY() {
        return maxMapOffsetY;
    }

    public int getMaxMapOffsetX() {
        return maxMapOffsetX;
    }
}
