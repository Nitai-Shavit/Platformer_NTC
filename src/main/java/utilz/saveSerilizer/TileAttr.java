package utilz.saveSerilizer;

import java.awt.*;
import java.util.List;

public class TileAttr {
    private int tileId;
    private List<Point> locations;

    public int getTileId() {
        return tileId;
    }

    public void setTileId(int tileId) {
        this.tileId = tileId;
    }

    public List<Point> getLocations() {
        return locations;
    }

    public void setLocations(List<Point> locations) {
        this.locations = locations;
    }

    @Override
    public String toString() {
        return "TileAttr{" +
                "tileId=" + tileId +
                ", locations=" + locations +
                '}';
    }
}
