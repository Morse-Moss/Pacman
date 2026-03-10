package com.cskaoyan.pacman.agent.ghost;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.LinkedList;
import java.util.Queue;

public class GhostManual implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        LinkedList<Position> queue = new LinkedList<>();
        LinkedList<Position> keyBoardQueue = gameStatus.ghostKeyBoardQueue;

        while (!keyBoardQueue.isEmpty()) {
            queue.offer(keyBoardQueue.poll());
        }
        return queue;
    }
}
