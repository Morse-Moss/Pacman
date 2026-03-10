package com.cskaoyan.pacmanapi.session;

import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacmanapi.dto.StartGameRequest;
import lombok.Data;

@Data
public class GameSession {
    public String sessionId;
    public GameStatus gameStatus;
    public String runStatus = "RUN";  // "RUN" or "OVER"
    public String message;
    public boolean paused = false;
    public int tickCount = 0;
    public boolean pacmanTurn = true;
    public StartGameRequest config;
    public long lastActivity = System.currentTimeMillis();
}
