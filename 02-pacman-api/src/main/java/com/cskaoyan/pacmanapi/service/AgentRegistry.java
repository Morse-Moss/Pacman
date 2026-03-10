package com.cskaoyan.pacmanapi.service;

import com.cskaoyan.pacman.agent.Agent;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Discovers all Agent implementations by scanning the classpath directory.
 * Works in exploded (spring-boot:run) mode where classes are on the filesystem.
 */
@Component
public class AgentRegistry {

    private static final List<String> PACMAN_AGENTS = List.of(
        "PacmanAStar", "PacmanAStar2",
        "PacmanBFS", "PacmanBFS2",
        "PacmanDFS", "PacmanDFS2",
        "PacmanMiniMax", "PacmanMiniMax2",
        "PacmanAlphaBeta",
        "PacmanAvoidDanger", "PacmanAvoidDanger2",
        "PacmanEatAllFoods",
        "PacmanRandomMove", "PacmanRandomMoveAvoidWall", "PacmanRandomMoveAvoidWallPro",
        "PacmanStop", "PacmanManual"
    );

    private static final List<String> GHOST_AGENTS = List.of(
        "GhostChasePacman", "GhostChasePacman2",
        "GhostRightMove", "GhostStop"
    );

    public List<String> getPacmanAgentNames() {
        return filterAvailable(PACMAN_AGENTS, "pacman");
    }

    public List<String> getGhostAgentNames() {
        return filterAvailable(GHOST_AGENTS, "ghost");
    }

    private List<String> filterAvailable(List<String> candidates, String subPackage) {
        List<String> available = new ArrayList<>();
        for (String name : candidates) {
            String fullName = "com.cskaoyan.pacman.agent." + subPackage + "." + name;
            try {
                Class<?> clazz = Class.forName(fullName);
                if (Agent.class.isAssignableFrom(clazz)) {
                    available.add(name);
                }
            } catch (ClassNotFoundException ignored) {
                // class not on classpath, skip
            }
        }
        return available.isEmpty() ? candidates : available;
    }
}
