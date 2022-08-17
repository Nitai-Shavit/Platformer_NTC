package world;

import java.awt.*;

import static main.Game.*;

public class GameMap {
    private Tile[][] gameMap;
    private TileManager tileManager;

    public GameMap(int[][] mapData) {
        this.tileManager = tileManager;
        readGameData(mapData);
    }

    private void readGameData(int[][] mapData) {
        int mapWidth = mapData[0].length;
        int mapHeight = mapData.length;
        this.gameMap = new Tile[mapHeight][mapWidth];
        for (int y = 0; y < mapHeight; y++) {
            for (int x = 0; x < mapWidth; x++) {
                this.gameMap[y][x] = tileManager.getTile(mapData[y][x]);
            }
        }
    }

    public Tile[][] getMapData() {
        return gameMap;
    }

    public boolean isTileSolid(float x,float y){
        return gameMap[(int)(y/(TILE_SIZE))][(int)(x/(TILE_SIZE))].isSolid();
    }


    public void draw(Graphics g) {
        g.setColor(Color.darkGray);
        for (int yTile = 0; yTile < TILES_IN_HEIGHT; yTile++) {
            for (int xTile = 0; xTile < TILES_IN_WIDTH; xTile++) {
                g.drawImage(gameMap[yTile][xTile].getSprite(),TILE_SIZE*xTile,TILE_SIZE*yTile,TILE_SIZE,TILE_SIZE,null);
                //Debug Grid:
                g.drawRect(xTile * TILE_SIZE, yTile * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

        }
    }
}
