package com.cskaoyan.pacman.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

/**
 * @ClassName MapLoader
 * @Version V1.0
 **/
public class MapLoader {
    public static List<String> load(String gameMap) {
        List<String> list = new ArrayList<>();
        try {
            String fileName = "map/" + gameMap;
            if (!gameMap.endsWith(".txt")) {
                fileName += ".txt";
            }
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line = null;
            while ((line = reader.readLine()) != null){
                list.add(line);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return list;

    }
}
