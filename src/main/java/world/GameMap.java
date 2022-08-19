package world;

import java.awt.*;
import java.util.Map;
import java.util.Objects;

import static main.Game.*;

public class GameMap {
    private Tile[][] gameMap;
    private TileManager tileManager;

    public GameMap(Map<String,int[][]> mapData) {
        this.tileManager = tileManager;
        readGameData(mapData);
    }


    private void readGameData(Map<String, int[][]> mapData) {
        int mapWidth = mapData.get("size")[0][0];
        int mapHeight = mapData.get("size")[0][1];
        this.gameMap = new Tile[mapHeight][mapWidth];
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                if (y == 0 || x == 0 || y == mapHeight - 1 || x == mapWidth - 1)
                    this.gameMap[y][x] = tileManager.getTile(1);
                else
                    this.gameMap[y][x] = tileManager.getTile(0);
            }
        }
            for (Map.Entry<String, int[][]> entry : mapData.entrySet()) {
                if(entry.getKey() == "size")
                    continue;
                for(int k = 0; k < entry.getValue().length; k++)
                    this.gameMap[entry.getValue()[k][0]][entry.getValue()[k][1]] = tileManager.getTile(Integer.parseInt(entry.getKey()));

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


    public void draw(Graphics g) {
        g.setColor(Color.darkGray);
        for (int yTile = 0; yTile < TILES_IN_HEIGHT; yTile++) {
            for (int xTile = 0; xTile < TILES_IN_WIDTH; xTile++) {
                g.drawImage(gameMap[yTile][xTile].getSprite(), TILE_SIZE * xTile, TILE_SIZE * yTile, TILE_SIZE, TILE_SIZE, null);
                //Debug Grid:
                g.drawRect(xTile * TILE_SIZE, yTile * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

        }
    }
}
