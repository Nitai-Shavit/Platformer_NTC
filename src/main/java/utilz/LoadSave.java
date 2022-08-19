package utilz;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;


public class LoadSave {

    public static final String PLAYER_ATLAS_DIR = "player_sprites/";
    public static final String MAP_ATLAS_DIR = "map_sprites/";
    public static final String TILE_ATLAS_DIR = "map_sprites/tiles/";
    public static final String USER_INTERFACE_DIR = "ui_sprites/";

    //
    public static BufferedImage getSpriteAtlas(String filePath, String fileName) {
        BufferedImage img = null;
        InputStream is = LoadSave.class.getResourceAsStream("/" + filePath + fileName);
        try {
            img = ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                is.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return img;
    }

    public static int[][] getMapData(String filePath, String fileName) {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> info;
        try {
            //converting the json string to a map of string object
            info = objectMapper.readValue(readJson(filePath,fileName), new TypeReference<Map<String, Object>>() {
            });
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        //converting the size to an actual int array
        int[] size = sizeToInt(info.get("size").toString());
        //converting the tiles into an int array of arrays
        int[][] tiles = tilesToInt(info.get("tiles").toString());
        tiles[0] = size;
        return tiles;
    }
    public static Map<String,int[][]> getMapData (){
        ObjectMapper mapper = new ObjectMapper();
        try {
            Map<?, ?> map;

            // create object mapper instance

            // convert JSON file to map
            map = mapper.readValue(LoadSave.class.getClassLoader().getResourceAsStream("maps/jsonTest.json"), Map.class);
            // print map entries
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                System.out.println(entry.getKey() + "=" + entry.getValue());
         }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
        Map<String, int[][]> map = new HashMap<>();
        int [][] size = {{40,22}};
        int [][] test = {{10,10},{10,11},{11,10},{11,11}};
        map.put("size", size);
        map.put("1", test);
        return map;
    }

    public static String readJson(String filePath, String fileName)
    {
        StringBuilder json = new StringBuilder();
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(LoadSave.class.getClassLoader().getResourceAsStream(filePath+fileName), StandardCharsets.UTF_8));
            String line;
            while ((line = in.readLine()) != null) {
                json.append(line);
            }
            in.close();
        } catch (IOException e) {
            throw new RuntimeException("Caught exception reading resource " + fileName, e);
        }
        return json.toString();
    }

    public static int[] sizeToInt(String info) {
        String[] strArr = info.replaceAll("\\[", "")
                .replaceAll(" ", "")
                .replaceAll("]", "")
                .split(",");
        int[] size = new int[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            size[i] = Integer.valueOf(strArr[i]);
        }
        return size;
    }

    public static int[][] tilesToInt(String info) {
        String[] strArr = info.replaceAll("\\[", "").replaceAll("],", "]").replaceAll(" ", "").split("]");
        String[] tilesArr = new String[strArr[0].length()];
        int[][] arr = new int[strArr.length + 1][strArr[0].length()];
        for (int i = 0; i < strArr.length; i++) {
            tilesArr = strArr[i].split(",");
            arr[i + 1][0] = Integer.valueOf(tilesArr[0]);
            arr[i + 1][1] = Integer.valueOf(tilesArr[1]);
            arr[i + 1][2] = Integer.valueOf(tilesArr[2]);
        }
        return arr;
    }
}


