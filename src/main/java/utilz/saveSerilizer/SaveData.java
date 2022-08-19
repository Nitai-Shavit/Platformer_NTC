package utilz.saveSerilizer;

import java.util.Map;

public class SaveData {
    private Size size;
    private Map<String, TileAttr> tilesMap;

    public SaveData() {
        this.size = new Size();
        this.size.width = 40;
        this.size.height = 22;
    }

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public Map<String, TileAttr> getTilesMap() {
        return tilesMap;
    }

    public void setTilesMap(Map<String, TileAttr> tilesMap) {
        this.tilesMap = tilesMap;
    }
}
