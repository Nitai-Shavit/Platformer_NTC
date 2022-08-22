package world;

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
        for (int y = 0; y < size.height; y++) {
            for (int x = 0; x < size.width; x++) {
                if (y == 0 || x == 0 || y == size.height - 1 || x == size.width - 1)
                    this.gameMap[y][x] = TileManager.getTile(1);
                else
                    this.gameMap[y][x] = TileManager.getTile(0);
            }
        }
        for (Map.Entry<String, TileAttr> entry : mapData.tilesMap.entrySet()) {
            if (entry.getKey().equals("size"))
                continue;
            entry.getValue().getLocations().forEach((point) -> {
                this.gameMap[point.y][point.x] = TileManager.getTile(entry.getValue().getTileId());
            });
        }
    }

    public Tile[][] getMapData() {
        return gameMap;
    }

    public boolean isTileSolid(float x, float y) {
        if ((int) (y / (TILE_SIZE)) < 0 || (int) (y / (TILE_SIZE)) >= gameMap.length)
            return true;
        if ((int) (x / (TILE_SIZE)) < 0 || (int) (x / (TILE_SIZE)) >= gameMap[0].length)
            return true;
        return gameMap[(int) (y / (TILE_SIZE))][(int) (x / (TILE_SIZE))].isSolid();
    }


    public void draw(Graphics g, int xMapOffset, int yMapOffset) {
        g.setColor(Color.darkGray);
        for (int yTile = 0; yTile < gameMap.length; yTile++) {
            for (int xTile = 0; xTile < gameMap[0].length; xTile++) {
                g.drawImage(gameMap[yTile][xTile].getSprite(), TILE_SIZE * xTile - xMapOffset, TILE_SIZE * yTile-yMapOffset, TILE_SIZE, TILE_SIZE, null);
                //Debug Grid:
                g.drawRect(xTile * TILE_SIZE - xMapOffset, yTile * TILE_SIZE-yMapOffset, TILE_SIZE, TILE_SIZE);
            }

        }
    }

    public int getMaxMapOffsetY() {
        return maxMapOffsetY;
    }

    public int getMaxMapOffsetX() {
        return maxMapOffsetX;
    }
}
