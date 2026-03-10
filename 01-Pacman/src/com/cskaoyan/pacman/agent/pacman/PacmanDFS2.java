package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.search.DfsUtil;

import java.util.Queue;

public class PacmanDFS2 implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        return DfsUtil.getPositions(gameStatus);
    }
}
