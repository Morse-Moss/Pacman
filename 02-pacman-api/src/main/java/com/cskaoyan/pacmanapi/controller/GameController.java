package com.cskaoyan.pacmanapi.controller;

import com.cskaoyan.pacmanapi.dto.*;
import com.cskaoyan.pacmanapi.service.AgentRegistry;
import com.cskaoyan.pacmanapi.service.GameEngineAdapter;
import com.cskaoyan.pacmanapi.service.GameSessionService;
import com.cskaoyan.pacmanapi.session.GameSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/game")
public class GameController {

    @Autowired
    private GameSessionService sessionService;

    @Autowired
    private GameEngineAdapter adapter;

    @PostMapping("/start")
    public ResponseEntity<?> start(@RequestBody(required = false) StartGameRequest req) {
        if (req == null) req = new StartGameRequest();
        GameSession session = sessionService.createSession(req);
        return ResponseEntity.ok(Map.of(
            "sessionId", session.sessionId,
            "state", adapter.buildDto(session)
        ));
    }

    @GetMapping("/{sessionId}/state")
    public ResponseEntity<GameStateDto> getState(@PathVariable String sessionId) {
        GameSession session = sessionService.getSession(sessionId);
        return ResponseEntity.ok(adapter.buildDto(session));
    }

    @PostMapping("/{sessionId}/tick")
    public ResponseEntity<StepResultDto> tick(@PathVariable String sessionId) {
        GameSession session = sessionService.tick(sessionId);
        return ResponseEntity.ok(buildStepResult(session));
    }

    @PostMapping("/{sessionId}/step")
    public ResponseEntity<StepResultDto> step(
            @PathVariable String sessionId,
            @RequestParam(defaultValue = "1") int n) {
        GameSession session = sessionService.step(sessionId, n);
        return ResponseEntity.ok(buildStepResult(session));
    }

    @PostMapping("/{sessionId}/pause")
    public ResponseEntity<?> pause(@PathVariable String sessionId) {
        GameSession session = sessionService.togglePause(sessionId);
        return ResponseEntity.ok(Map.of("paused", session.paused));
    }

    @PostMapping("/{sessionId}/reset")
    public ResponseEntity<GameStateDto> reset(@PathVariable String sessionId) {
        GameSession session = sessionService.reset(sessionId);
        return ResponseEntity.ok(adapter.buildDto(session));
    }

    @DeleteMapping("/{sessionId}")
    public ResponseEntity<?> delete(@PathVariable String sessionId) {
        sessionService.deleteSession(sessionId);
        return ResponseEntity.ok(Map.of("deleted", true));
    }

    @PostMapping("/{sessionId}/manual")
    public ResponseEntity<?> manual(
            @PathVariable String sessionId,
            @RequestBody Map<String, String> body) {
        String direction = body.get("direction");
        sessionService.injectManualMove(sessionId, direction);
        return ResponseEntity.ok(Map.of("ok", true));
    }

    private StepResultDto buildStepResult(GameSession session) {
        StepResultDto result = new StepResultDto();
        result.sessionId = session.sessionId;
        result.tickCount = session.tickCount;
        result.runStatus = session.runStatus;
        result.message = session.message;
        result.state = adapter.buildDto(session);
        return result;
    }
}
