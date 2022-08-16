package managers;

import objects.Tile;
import utilz.LoadSave;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.SplittableRandom;


public class TileManager {
    public BufferedImage atlas;
    public HashMap<String, Tile> tiles = new HashMap<String, Tile>();
    private String spriteAtlasPath;


    public TileManager() {
        loadAtlas();
        createTiles();
    }

    private void loadAtlas() {
        BufferedImage img = LoadSave.getSpriteAtlas(LoadSave.LEVEL_ATLAS_DIR, "ForestTileSet.png");
    }


    private void createTiles() {
        tiles.put("AIR", new Tile("Air",4,0));
        tiles.put("DIRT", new Tile("Dirt", 1, 1));

    }

    private BufferedImage getSprite(int xSpriteCord, int ySpriteCord) {
        return atlas.getSubimage(32 * xSpriteCord, 32 * ySpriteCord, 32, 32);
    }

//
//    public BufferedImage getSprite(int id, int spriteIndex) {
////        return tiles.get(id).getSprite();
//    }
}
