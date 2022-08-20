package world;

import main.Game;
import utilz.LoadSave;

import java.awt.image.BufferedImage;
import java.util.HashMap;


public class TileManager {
    public BufferedImage atlas;
    public static HashMap<Integer, Tile> tiles = new HashMap<>();
    private String spriteAtlasPath;
    private final Game game;


    public TileManager(Game game) {
        this.game = game;
        loadAtlas();
        createTiles();
    }

    public static Tile getTile(int tileId) {
        return tiles.get(tileId);
    }

    private void loadAtlas() {
        atlas = LoadSave.getSpriteAtlas(LoadSave.TILE_ATLAS_DIR, "Tile_1.png");
    }


    private void createTiles() {
        addTile(0, 10, false);
        addTile(1, 12, true);
        addTile(2, 1, true);
    }

    private void addTile(int id, int spriteIndex, boolean solid) {
        Tile tile = new Tile(id, spriteIndex, solid);
        tile.setSprite(getSpriteByIndex(spriteIndex));
        tiles.put(id, tile);
    }

    private BufferedImage getSpriteByIndex(int spriteIndex) {
        int atlasRowSize = atlas.getWidth() / 32;
        return atlas.getSubimage(32 * (spriteIndex % atlasRowSize), 32 * (spriteIndex / atlasRowSize), 32, 32);

    }

    private BufferedImage getSprite(int xSpriteCord, int ySpriteCord) {
        return atlas.getSubimage(32 * xSpriteCord, 32 * ySpriteCord, 32, 32);
    }

}
