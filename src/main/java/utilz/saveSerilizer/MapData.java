package utilz.saveSerilizer;

import java.util.Map;

public class MapData {
    public Size size;
    public Map<String, TileAttr> tilesMap;

    public MapData() {
        this.size = new Size();
        this.size.width = 40;
        this.size.height = 22;
    }

    @Override
    public String toString() {
        return "SaveData{" +
                "size=" + size +
                ", tilesMap=" + tilesMap +
                '}';
    }
}
