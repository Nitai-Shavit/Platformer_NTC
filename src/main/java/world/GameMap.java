package world;

import utilz.saveSerilizer.SaveData;
import utilz.saveSerilizer.Size;
import utilz.saveSerilizer.TileAttr;

import java.awt.*;
import java.util.Map;

import static main.Game.*;

public class GameMap {
    private Tile[][] gameMap;

    public GameMap(SaveData mapData) {
        readGameData(mapData);
    }


    private void readGameData(SaveData mapData) {
        Size size = mapData.getSize();
        this.gameMap = new Tile[size.height][size.width];
        for (int y = 0; y < size.height; y++) {
            for (int x = 0; x < size.width; x++) {
                if (y == 0 || x == 0 || y == size.height - 1 || x == size.width - 1)
                    this.gameMap[y][x] = TileManager.getTile(1);
                else
                    this.gameMap[y][x] = TileManager.getTile(0);
            }
        }
        for (Map.Entry<String, TileAttr> entry : mapData.getTilesMap().entrySet()) {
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
