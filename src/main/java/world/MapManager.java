package world;

import main.Game;
import utilz.LoadSave;

import java.util.HashMap;

public class MapManager {
    private static HashMap<Integer, GameMap> maps = new HashMap<>();

    public MapManager(Game game) {
//        importTileSet();
        loadMaps();
    }


    private void loadMaps() {
        maps.put(0, new GameMap(LoadSave.getMapData(LoadSave.MAPS_DIR, "jsonTest.json")));
        maps.put(1, new GameMap(LoadSave.getMapData(LoadSave.MAPS_DIR,"map_1.json")));
    }

    public static GameMap getMapbyId(int id) {
        return maps.get(id);
    }
}
