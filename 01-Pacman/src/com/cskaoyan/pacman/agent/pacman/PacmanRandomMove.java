package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 随机移动有可能导致问题：撞墙，导致游戏结束
 * 让他随机移动而不撞墙
 */
public class PacmanRandomMove implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        LinkedList<Position> queue = new LinkedList<>();
        // 让Pacman随机移动，移动的方法都有哪些呢？ 上下左右
        // 随机生成一个数字，0-3，代表上下左右
        int random = (int) (Math.random() * 4);
        switch (random) {
            case 0:
                queue.offer(Position.UP);
                break;
            case 1:
                queue.offer(Position.DOWN);
                break;
            case 2:
                queue.offer(Position.LEFT);
                break;
            case 3:
                queue.offer(Position.RIGHT);
                break;
        }

        return queue;
    }
}
