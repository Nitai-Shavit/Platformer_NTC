package world;

public class Portal extends Tile{

    int transferMapId;

    int xSpawn,ySpawn; // Where do you spawn in new map.
    public Portal(int tileId, int spriteIndex, boolean solid,int transferMapId,int xSpawn,int ySpawn){
        super(tileId,spriteIndex,solid);
        this.transferMapId = transferMapId;
        this.xSpawn = xSpawn;
        this.ySpawn = ySpawn;
    }
    @Override
    public boolean isPortal()
    {
        return true;
    }

    public int getTransferMapId() {
        return transferMapId;
    }

    public void setTransferMapId(int transferMapId) {
        this.transferMapId = transferMapId;
    }

    public int getxSpawn() {
        return xSpawn;
    }

    public void setxSpawn(int xSpawn) {
        this.xSpawn = xSpawn;
    }

    public int getySpawn() {
        return ySpawn;
    }

    public void setySpawn(int ySpawn) {
        this.ySpawn = ySpawn;
    }
}
