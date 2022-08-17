package world;

import main.Game;
import utilz.LoadSave;

import java.awt.image.BufferedImage;
import java.util.HashMap;


public class TileManager {
    public BufferedImage atlas;
    public static HashMap<Integer, Tile> tiles = new HashMap<Integer, Tile>();
    private String spriteAtlasPath;
    private Game game;


    public TileManager(Game game) {
        this.game = game;
        loadAtlas();
        createTiles();
    }

    public static Tile getTile(int tileId) {
        return tiles.get(tileId);
    }

    private void loadAtlas() {
        atlas = LoadSave.getSpriteAtlas(LoadSave.MAP_ATLAS_DIR, "ForestTileSet.png");
    }


    private void createTiles() {
        tiles.put(0, new Tile(0,getSprite(0,4),false));
        tiles.put(1, new Tile(1,getSprite(1,1),true));
    }

    private BufferedImage getSprite(int xSpriteCord, int ySpriteCord) {
        return atlas.getSubimage(32 * xSpriteCord, 32 * ySpriteCord, 32, 32);
    }

}
