package world;

import main.Game;
import utilz.LoadSave;

import java.awt.*;
import java.awt.image.BufferedImage;

import static main.Game.*;

public class MapManager {
    private BufferedImage[] map_sprite;
    private GameMap mapOne;

    public MapManager(Game game) {
        importTileSet();
        mapOne = new GameMap(LoadSave.getMapData("maps/","testGen.txt"));
    }

    private void importTileSet() {
        BufferedImage img = LoadSave.getSpriteAtlas(LoadSave.MAP_ATLAS_DIR, "ForestTileSet.png");
        map_sprite = new BufferedImage[64];
        int index;
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < 11; i++) {
                index = j * 12 + i;
                map_sprite[index] = img.getSubimage(i * 32, j * 32, 32, 32);
            }

        }
    }

//    public void draw(Graphics g) {
//        g.setColor(Color.black);
//        for (int j = 0; j < TILES_IN_HEIGHT; j++) {
//            for (int i = 0; i < TILES_IN_WIDTH; i++) {
//                int index = mapOne.getSpriteIndex(i, j);
//                g.drawImage(map_sprite[index], TILE_SIZE * i, TILE_SIZE * j, TILE_SIZE, TILE_SIZE, null);
//                // Grid Debug:
//                g.drawRect((int) (i * 32 * SCALE), (int) (j * 32 * SCALE), (int)(32 * SCALE), (int)(32 * SCALE));
//
//            }
//        }
//    }

    public GameMap getCurrentMap() {
        return mapOne;
    }

    public void update() {

    }


}
