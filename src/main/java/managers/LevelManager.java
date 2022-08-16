package managers;

import levels.Level;
import main.Game;
import objects.Tile;
import utilz.LoadSave;

import java.awt.*;
import java.awt.image.BufferedImage;

import static main.Game.*;

public class LevelManager {
    private BufferedImage[] level_sprite;
    private Game game;
    private Level levelone;

    public LevelManager(Game game) {
        this.game = game;
        importTileSet();
        levelone = new Level(LoadSave.getLevelData());
    }

    public Tile[][] getLevel() {

    }

    public String[][] getLevelData(int levelid){
        String[][] levelData = createEmptyLevel(20,20);
        LoadSave.getLevelData(levelid);
        return levelData;

    }

    private void importTileSet() {
        BufferedImage img = LoadSave.getSpriteAtlas(LoadSave.LEVEL_ATLAS_DIR, "ForestTileSet.png");
        level_sprite = new BufferedImage[64];
        int index;
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < 11; i++) {
                index = j * 12 + i;
                level_sprite[index] = img.getSubimage(i * 32, j * 32, 32, 32);
            }

        }
    }
    public static String[][] createEmptyLevel(int levelHeight,int levelWidth) {
        String[][] leveldata = new String[levelHeight][levelWidth];
        for (int y = 0; y < levelHeight; y++) {
            for (int x = 0; x < levelWidth; x++) {
                leveldata[y][x] = "air";
            }
        }
        return leveldata;
    }

    public void draw(Graphics g) {
        g.setColor(Color.black);
        for (int j = 0; j < TILES_IN_HEIGHT; j++) {
            for (int i = 0; i < TILES_IN_WIDTH; i++) {
                int index = levelone.getSpriteIndex(i, j);
                g.drawImage(level_sprite[index], TILE_SIZE * i, TILE_SIZE * j, TILE_SIZE, TILE_SIZE, null);
                // Grid Debug:
                g.drawRect((int) (i * 32 * SCALE), (int) (j * 32 * SCALE), (int)(32 * SCALE), (int)(32 * SCALE));

            }
        }
    }

    public int[][] getCurrentLevel() {
        return levelone.getLevelData();
    }

    public void update() {

    }
}
