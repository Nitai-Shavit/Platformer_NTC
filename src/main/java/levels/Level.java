package levels;

import objects.Tile;

public class Level {
    private int levelHeight;
    private int levelWidth;
    private int levelId;
    private Tile[][] level;

    public Level(int[][] levelData){
        this.levelData = levelData;
    }

    public int[][] getLevelData() {
        return levelData;
    }

    public int getSpriteIndex(int x, int y){
        return levelData[y][x];
    }
}
