package world;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Tile {

    private final int tileID;
    private final boolean solid;
    private final int spriteIndex;
    private ArrayList<Collision> collisions = new ArrayList<>();
    private BufferedImage sprite;

    public Tile(int tileId, int spriteIndex, boolean solid) {
        this.tileID = tileId;
        this.spriteIndex = spriteIndex;
        this.solid = solid;
    }


    public boolean isPortal(){
        return false;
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

    public boolean hasCollision(){
        return !collisions.isEmpty();
    }

    public void addCollision(Collision collision){
        this.collisions.add(collision);
    }
}
