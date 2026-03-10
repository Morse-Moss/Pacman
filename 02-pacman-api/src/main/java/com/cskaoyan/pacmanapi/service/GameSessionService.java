package com.cskaoyan.pacmanapi.service;

import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacmanapi.dto.StartGameRequest;
import com.cskaoyan.pacmanapi.session.GameSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class GameSessionService {

    private final ConcurrentHashMap<String, GameSession> sessions = new ConcurrentHashMap<>();

    @Autowired
    private GameEngineAdapter adapter;

    public GameSession createSession(StartGameRequest req) {
        GameSession session = new GameSession();
        session.sessionId = UUID.randomUUID().toString();
        session.config = req;

        GameStatus gs = adapter.init(req.getMapName(), req.getPacmanAgent(), req.getGhostAgent(), req.getDepth());
        session.gameStatus = gs;

        sessions.put(session.sessionId, session);
        return session;
    }

    public GameSession getSession(String sessionId) {
        GameSession session = sessions.get(sessionId);
        if (session == null) throw new IllegalArgumentException("Session not found: " + sessionId);
        return session;
    }

    public GameSession tick(String sessionId) {
        GameSession session = getSession(sessionId);
        adapter.tick(session);
        return session;
    }

    public GameSession step(String sessionId, int n) {
        GameSession session = getSession(sessionId);
        for (int i = 0; i < n; i++) {
            adapter.tick(session, true); // ignore pause state for step
            if ("OVER".equals(session.runStatus)) break;
        }
        return session;
    }

    public GameSession togglePause(String sessionId) {
        GameSession session = getSession(sessionId);
        session.paused = !session.paused;
        return session;
    }

    public GameSession reset(String sessionId) {
        GameSession session = getSession(sessionId);
        StartGameRequest req = session.config;
        GameStatus gs = adapter.init(req.getMapName(), req.getPacmanAgent(), req.getGhostAgent(), req.getDepth());
        session.gameStatus = gs;
        session.runStatus = "RUN";
        session.message = null;
        session.tickCount = 0;
        session.pacmanTurn = true;
        session.paused = false;
        session.lastActivity = System.currentTimeMillis();
        return session;
    }

    public void deleteSession(String sessionId) {
        sessions.remove(sessionId);
    }

    public void injectManualMove(String sessionId, String direction) {
        GameSession session = getSession(sessionId);
        com.cskaoyan.pacman.draw.Position pos;
        try {
            pos = com.cskaoyan.pacman.draw.Position.valueOf(direction.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid direction: " + direction);
        }
        session.gameStatus.keyBoardQueue.offer(pos);
    }

    // Clean up sessions inactive for more than 30 minutes
    @Scheduled(fixedDelay = 300_000)
    public void cleanupSessions() {
        long cutoff = System.currentTimeMillis() - 30 * 60 * 1000L;
        sessions.entrySet().removeIf(e -> e.getValue().lastActivity < cutoff);
    }
}
