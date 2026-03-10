package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.LinkedList;
import java.util.Queue;

public class PacmanEatIntroduction2Food implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        Queue<Position> queue = new LinkedList<>();
        queue.offer(Position.RIGHT);
        queue.offer(Position.RIGHT);
        queue.offer(Position.RIGHT);
        queue.offer(Position.RIGHT);
        queue.offer(Position.RIGHT);
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
        return queue;
    }
}
