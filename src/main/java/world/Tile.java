package world;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Tile {

    protected final int tileID;
    protected final boolean solid;
    protected final int spriteIndex;
    protected ArrayList<Collision> collisions = new ArrayList<>();
    protected BufferedImage sprite;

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

    public ArrayList<Collision> getCollisions(){
        return this.collisions;
    }
    public boolean hasCollision(){
        return !collisions.isEmpty();
    }

    public void addCollision(Collision collision){
        this.collisions.add(collision);
    }
}
