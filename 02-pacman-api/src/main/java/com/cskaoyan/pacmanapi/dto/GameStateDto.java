package com.cskaoyan.pacmanapi.dto;

import lombok.Data;
import java.util.List;

@Data
public class GameStateDto {
    public String sessionId;
    public String runStatus;   // "RUN" or "OVER"
    public String message;
    public int tickCount;
    public boolean paused;
    public int mapWidth;
    public int mapHeight;
    public boolean[][] walls;
    public boolean[][] foods;
    public int availableFoods;
    public int totalFoods;
    public CoordinateDto pacman;
    public List<CoordinateDto> ghosts;
    public VisualizationDto visualization;
}
