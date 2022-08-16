package objects;

import managers.TileManager;
import utilz.LoadSave;

import java.awt.image.BufferedImage;

public class Tile {

    private String tileName;
    private int xSpriteCord, ySpriteCord;
    private BufferedImage sprite;

    public Tile(String tileName, int xSpriteCord, int ySpriteCord) {
        this.tileName = tileName;
        this.xSpriteCord = xSpriteCord;
        this.ySpriteCord = ySpriteCord;
    }



    public BufferedImage getSprite() {
        return sprite;
    }

    public void setSprite(BufferedImage sprite) {
        this.sprite = sprite;
    }

}
