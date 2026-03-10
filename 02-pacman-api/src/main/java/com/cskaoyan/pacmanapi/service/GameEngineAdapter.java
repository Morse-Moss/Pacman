package com.cskaoyan.pacmanapi.service;

import com.cskaoyan.pacman.config.GameParameter;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Ghost;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacmanapi.dto.*;
import com.cskaoyan.pacmanapi.session.GameSession;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Facade over the existing Pacman game engine.
 * Handles GameParameter injection, game state construction, tick execution, and DTO building.
 */
@Component
public class GameEngineAdapter {

    /**
     * Initialize a new game session.
     * Sets GameParameter static fields BEFORE constructing GameStatus,
     * so PacMan/Ghost constructors pick up the correct agent names.
     */
    public synchronized GameStatus init(String mapName, String pacmanAgent, String ghostAgent, int depth) {
        try {
            // Ensure mapName has .txt extension for MapLoader
            String mapFile = mapName.endsWith(".txt") ? mapName : mapName + ".txt";

            // Override GameParameter static fields before GameStatus construction
            GameParameter.gameMap = mapFile;
            GameParameter.pacmanAgent = pacmanAgent;
            GameParameter.ghostAgent = ghostAgent;
            GameParameter.depth = depth;
            GameParameter.timedRedraw = 100;
            GameParameter.ratio = 20;
            GameParameter.foodRatio = 20;
            GameParameter.visiblePath = true;
            GameParameter.bgColor = 0x8B0000;
            GameParameter.wallColor = 0x111111;
            GameParameter.foodColor = 0xFF0000;
            GameParameter.pacmanColor = 0xFFAA00;
            GameParameter.pacmanEyesColor = 0xFF0000;
            GameParameter.pathColor = 0xB2EC45;
            GameParameter.searchedModuleColor = 0xEEEE00;

            // Pre-load agent classes to verify they exist
            try {
                Class.forName("com.cskaoyan.pacman.agent.pacman." + pacmanAgent);
                Class.forName("com.cskaoyan.pacman.agent.ghost." + ghostAgent);
            } catch (ClassNotFoundException e) {
                throw new IllegalArgumentException("Agent class not found: " + e.getMessage());
            }

            return new GameStatus(mapFile);
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize game: " + e.getMessage(), e);
        }
    }

    /**
     * Execute one tick: alternates pacman/ghost move, then checks game status.
     * Returns updated session (mutates in place).
     */
    public void tick(GameSession session) {
        tick(session, false);
    }

    /**
     * Execute one tick with option to ignore pause state.
     * @param ignorePause if true, executes even when paused (for step button)
     */
    public void tick(GameSession session, boolean ignorePause) {
        if ("OVER".equals(session.runStatus)) return;
        if (!ignorePause && session.paused) return;

        GameStatus gs = session.gameStatus;

        try {
            if (session.pacmanTurn) {
                gs.pacmanMove();
            } else {
                if (gs.ghostList != null && !gs.ghostList.isEmpty()) {
                    gs.ghostMove();
                }
            }
            session.pacmanTurn = !session.pacmanTurn;
            session.tickCount++;
            session.lastActivity = System.currentTimeMillis();

            checkStatus(session);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Tick failed: " + e.getMessage(), e);
        }
    }

    private void checkStatus(GameSession session) {
        GameStatus gs = session.gameStatus;
        Coordinate pacmanCoord = gs.pacMan.coordinate;

        // Check if Pacman is out of bounds
        if (pacmanCoord.x < 0 || pacmanCoord.x >= gs.walls.length ||
            pacmanCoord.y < 0 || pacmanCoord.y >= gs.walls[0].length) {
            session.runStatus = "OVER";
            session.message = "Pacman越界了";
            return;
        }

        // Pacman hit wall
        if (gs.walls[pacmanCoord.x][pacmanCoord.y]) {
            session.runStatus = "OVER";
            session.message = "Pacman撞墙了";
            return;
        }

        // Ghost hit wall
        if (gs.ghostList != null) {
            for (Ghost ghost : gs.ghostList) {
                Coordinate gc = ghost.coordinate;
                // Check if Ghost is out of bounds
                if (gc.x < 0 || gc.x >= gs.walls.length ||
                    gc.y < 0 || gc.y >= gs.walls[0].length) {
                    session.runStatus = "OVER";
                    session.message = "幽灵越界了";
                    return;
                }
                if (gs.walls[gc.x][gc.y]) {
                    session.runStatus = "OVER";
                    session.message = "幽灵撞墙了";
                    return;
                }
            }

            // Ghost meets Pacman
            for (Ghost ghost : gs.ghostList) {
                if (ghost.coordinate.equals(pacmanCoord)) {
                    session.runStatus = "OVER";
                    session.message = "Pacman被幽灵吃掉了！";
                    return;
                }
            }
        }

        // Pacman eats food
        if (gs.foods[pacmanCoord.x][pacmanCoord.y]) {
            gs.foods[pacmanCoord.x][pacmanCoord.y] = false;
            gs.availableFoods--;
        }

        // All food eaten
        if (gs.availableFoods < 1) {
            session.runStatus = "OVER";
            session.message = "食物全部吃完，游戏胜利！";
        }
    }

    public GameStateDto buildDto(GameSession session) {
        GameStatus gs = session.gameStatus;
        GameStateDto dto = new GameStateDto();

        dto.sessionId = session.sessionId;
        dto.runStatus = session.runStatus;
        dto.message = session.message;
        dto.tickCount = session.tickCount;
        dto.paused = session.paused;
        dto.mapWidth = gs.xNum;
        dto.mapHeight = gs.yNum;
        dto.walls = gs.walls;
        dto.foods = gs.foods;
        dto.availableFoods = gs.availableFoods;
        dto.totalFoods = gs.totalFoods;
        dto.pacman = new CoordinateDto(gs.pacMan.coordinate.x, gs.pacMan.coordinate.y);

        List<CoordinateDto> ghosts = new ArrayList<>();
        if (gs.ghostList != null) {
            for (Ghost g : gs.ghostList) {
                ghosts.add(new CoordinateDto(g.coordinate.x, g.coordinate.y));
            }
        }
        dto.ghosts = ghosts;

        // Visualization data
        VisualizationDto viz = new VisualizationDto();

        // Pacman traversed nodes (search explored cells)
        List<CoordinateDto> traversed = new ArrayList<>();
        if (gs.pacMan.pacmanTraversedNodes != null) {
            for (Coordinate c : gs.pacMan.pacmanTraversedNodes) {
                traversed.add(new CoordinateDto(c.x, c.y));
            }
        }
        viz.traversedNodes = traversed;

        // Pacman planned route (linked list of nodes, end -> start, so reverse)
        List<CoordinateDto> route = new ArrayList<>();
        Node node = gs.pacMan.routerPaint;
        while (node != null) {
            route.add(new CoordinateDto(node.coordinate.x, node.coordinate.y));
            node = node.preNode;
        }
        Collections.reverse(route);
        viz.routePath = route;

        // Ghost traversed nodes
        List<CoordinateDto> ghostTraversed = new ArrayList<>();
        if (gs.ghostList != null) {
            for (Ghost g : gs.ghostList) {
                if (g.ghostTraversedNodes != null) {
                    for (Coordinate c : g.ghostTraversedNodes) {
                        ghostTraversed.add(new CoordinateDto(c.x, c.y));
                    }
                }
            }
        }
        viz.ghostTraversedNodes = ghostTraversed;

        dto.visualization = viz;
        return dto;
    }
}
