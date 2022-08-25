package utilz;

import com.fasterxml.jackson.databind.ObjectMapper;
import utilz.saveSerilizer.MapData;
import utilz.saveSerilizer.TileAttr;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;


public class LoadSave {

    public static final String PLAYER_ATLAS_DIR = "player_sprites/";
    public static final String MAP_ATLAS_DIR = "map_sprites/";
    public static final String TILE_ATLAS_DIR = "map_sprites/tiles/";
    public static final String USER_INTERFACE_DIR = "ui_sprites/";
    public static final String MAPS_DIR = "maps/";    public static final String CREATURE_SPRITE_DIR = "entities_sprites/creatures/";

    public static BufferedImage getSpriteAtlas(String filePath, String fileName) {
        BufferedImage img = null;
        InputStream is = LoadSave.class.getResourceAsStream("/" + filePath + fileName);
        try {
            assert is != null;
            img = ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return img;
    }

    public static MapData getMapData(String filepath, String filename) {
        ObjectMapper mapper = new ObjectMapper();
        MapData map = new MapData();
        try {
            // convert JSON file to map
            map = mapper.readValue(LoadSave.class.getClassLoader().getResourceAsStream(filepath.concat(filename)), MapData.class);
            // print map entries
            for (Map.Entry<String, TileAttr> entry : map.tilesMap.entrySet()) {
                System.out.println(entry.getKey() + "=" + entry.getValue());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return map;
    }
}


