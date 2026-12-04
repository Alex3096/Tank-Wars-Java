package tankrotationexample.util;

import tankrotationexample.game.GameObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class MapLoader {
    private static Map<String, String> maps = new HashMap<>() {{
        put("level1", "maps/level1.csv");
        put("level2", "maps/level2.csv");
        put("level3", "maps/level3.csv");
    }};

    public static List<GameObject> loadMapObjects(final String level, boolean skipTanks) {
        InputStreamReader isr = new InputStreamReader(
                AssetManager.class.getClassLoader().getResourceAsStream(maps.get(level))
        );
        List<GameObject> objects = new ArrayList<>();
        try (BufferedReader mapReader = new BufferedReader(isr)) {
            int row = 0;
            while (mapReader.ready()) {
                String[] items = mapReader.readLine().trim().split(",");
                for (int col = 0; col < items.length; col++) {
                    String gameObjectType = items[col];
                    if (Objects.equals(gameObjectType, "0")) continue; // Skip empty spaces

                    // Skip tanks if requested
                    if (skipTanks && gameObjectType.equals("tank")) {
                        continue; // Skip tank objects from map
                    }

                    objects.add(
                            GameObject.newInstance(gameObjectType, col * 32, row * 32)
                    );
                }
                row++;
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return objects;
    }

}
