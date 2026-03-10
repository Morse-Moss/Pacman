package com.cskaoyan.pacmanapi.controller;

import com.cskaoyan.pacmanapi.service.AgentRegistry;
import com.cskaoyan.pacmanapi.service.MapRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/meta")
public class MetaController {

    @Autowired
    private AgentRegistry agentRegistry;

    @Autowired
    private MapRegistry mapRegistry;

    @GetMapping("/maps")
    public ResponseEntity<?> getMaps() {
        return ResponseEntity.ok(mapRegistry.getMapNames());
    }

    @GetMapping("/agents")
    public ResponseEntity<?> getAgents() {
        return ResponseEntity.ok(Map.of(
            "pacmanAgents", agentRegistry.getPacmanAgentNames(),
            "ghostAgents", agentRegistry.getGhostAgentNames()
        ));
    }
}
