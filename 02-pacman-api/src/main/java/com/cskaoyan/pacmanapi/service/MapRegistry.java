package com.cskaoyan.pacmanapi.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class MapRegistry {

    @Value("${pacman.maps-dir:../01-Pacman/map}")
    private String mapsDir;

    public List<String> getMapNames() {
        File dir = new File(mapsDir);
        if (!dir.exists() || !dir.isDirectory()) {
            // fallback: try relative to working directory
            dir = new File("map");
        }
        File[] files = dir.listFiles((d, name) -> name.endsWith(".txt"));
        if (files == null) return new ArrayList<>();
        return Arrays.stream(files)
                .map(f -> f.getName().replace(".txt", ""))
                .sorted()
                .collect(Collectors.toList());
    }
}
