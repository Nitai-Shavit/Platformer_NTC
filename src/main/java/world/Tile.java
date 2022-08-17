package world;

import java.awt.image.BufferedImage;

public class Tile {

    private int tileid;
    private boolean solid;
    private BufferedImage sprite;

    public Tile(int tileid,BufferedImage sprite,boolean solid) {
        this.tileid = tileid;
        this.sprite = sprite;
        this.solid = solid;
    }



    public BufferedImage getSprite() {
        return sprite;
    }

    public void setSprite(BufferedImage sprite) {
        this.sprite = sprite;
    }

    public boolean isSolid() {
        return solid;
    }
}
