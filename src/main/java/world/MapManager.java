package world;

import main.Game;
import utilz.LoadSave;

import java.awt.image.BufferedImage;
import java.util.HashMap;

public class MapManager {
    private BufferedImage[] map_sprite;
    private static HashMap<Integer, GameMap> maps = new HashMap<>();

    public MapManager(Game game) {
        importTileSet();
        loadMaps();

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

    private void loadMaps() {
        maps.put(0, new GameMap(LoadSave.getMapData(LoadSave.MAPS_DIR, "jsonTest.json")));
    }

    public static GameMap getMapbyId(int id) {
        return maps.get(id);
    }

    public GameMap getCurrentMap() {
        return maps.get(0);
    }

}
