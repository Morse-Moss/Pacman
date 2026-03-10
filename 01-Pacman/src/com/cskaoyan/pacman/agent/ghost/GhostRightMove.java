package com.cskaoyan.pacman.agent.ghost;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 幽灵右移了几步
 */
public class GhostRightMove implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        Queue<Position> queue = new LinkedList<>();
        queue.add(Position.RIGHT);
        return queue;
    }
}
