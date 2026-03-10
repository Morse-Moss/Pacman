package com.cskaoyan.pacmanapi.dto;

import lombok.Data;

@Data
public class StartGameRequest {
    private String mapName = "10_battle";
    private String pacmanAgent = "PacmanMiniMax2";
    private String ghostAgent = "GhostChasePacman2";
    private int depth = 7;
}
