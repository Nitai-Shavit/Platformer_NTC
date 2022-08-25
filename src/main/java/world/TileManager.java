package world;

import main.Game;
import utilz.LoadSave;

import java.awt.image.BufferedImage;
import java.util.HashMap;


public class TileManager {
    public HashMap<Integer,BufferedImage> atlas = new HashMap<>();
    public static HashMap<Integer, Tile> tiles = new HashMap<>();
    private String spriteAtlasPath;
    private final Game game;
    private final int numOfTiles = 10;


    public TileManager(Game game) {
        this.game = game;
        loadAtlas(0);
        loadAtlas(1);
        loadAtlas(10);
        initTiles();
        createTiles();
    }

    private void initTiles() {
        for (int i = 0; i < numOfTiles; i++) {

        }
    }

    public static Tile getTile(int tileId) {
        return tiles.get(tileId);
    }

    private void loadAtlas(int tileid) {
        atlas.put(tileid, LoadSave.getSpriteAtlas(LoadSave.TILE_ATLAS_DIR + "Tile_" + tileid + ".png"));
    }

    private void createTiles() {
        addTile(0, 0, false);
        addTile(1, 12, true);
//        addTile(2, 1, true);
        addPortal(10, 0, true, 1, 100, 100);

    }

    private void addTile(int id, int spriteIndex, boolean solid) {
        Tile tile = new Tile(id, spriteIndex, solid);
        tile.setSprite(getSpriteByIndex(id,spriteIndex));
        if(tile.isSolid())
            tile.addCollision(Collision.SOLID);
        tiles.put(id, tile);
    }

    private void addPortal(int id, int spriteIndex, boolean solid, int transferMapId, int xSpawn, int ySpawn) {
        Tile tile = new Portal(id, spriteIndex, solid, transferMapId, xSpawn, ySpawn);
        tile.setSprite(getSpriteByIndex(id,spriteIndex));
            tile.addCollision(Collision.PORTAL);
        tiles.put(id, tile);
    }

    private BufferedImage getSpriteByIndex(int id,int spriteIndex) {
        int atlasRowSize = atlas.get(id).getWidth() / 32;
        return atlas.get(id).getSubimage(32 * (spriteIndex % atlasRowSize), 32 * (spriteIndex / atlasRowSize), 32, 32);

    }

//    private BufferedImage getSprite(int xSpriteCord, int ySpriteCord) {
//        return atlas.getSubimage(32 * xSpriteCord, 32 * ySpriteCord, 32, 32);
//    }

}
