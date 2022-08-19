package world;

import java.awt.image.BufferedImage;

public class Tile {

    private final int tileid;
    private final boolean solid;
    private final int spriteIndex;
    private BufferedImage sprite;

    public Tile(int tileid, int spriteIndex, boolean solid) {
        this.tileid = tileid;
        this.spriteIndex = spriteIndex;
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
