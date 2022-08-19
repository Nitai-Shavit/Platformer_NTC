package world;

import main.Game;
import utilz.LoadSave;

import java.awt.image.BufferedImage;

public class MapManager {
    private BufferedImage[] map_sprite;
    private final GameMap mapOne;

    public MapManager(Game game) {
        importTileSet();
        mapOne = new GameMap(LoadSave.getMapData("maps/","jsonTest.json"));
    }

    private void importTileSet() {
        BufferedImage img = LoadSave.getSpriteAtlas(LoadSave.TILE_ATLAS_DIR, "Tile_1.png");
        map_sprite = new BufferedImage[64];
        int index;
        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < 11; i++) {
                index = j * 12 + i;
                map_sprite[index] = img.getSubimage(i * 32, j * 32, 32, 32);
            }
        }
    }

    public GameMap getCurrentMap() {
        return mapOne;
    }

}
