package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 这个Agent仅仅适配于introduction2这张地图，没有通用性
 * 接下来我们来做一个手动控制（键盘控制，比如↑↓←→或wsad）
 */
public class PacmanEatAllFoods implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        // todo: 自己写行进计划，把01_introduction2.txt中的所有的食物吃掉
        LinkedList<Position> queue = new LinkedList<>();
        queue.offer(Position.LEFT);
        queue.offer(Position.LEFT);
        queue.offer(Position.LEFT);
        queue.offer(Position.LEFT);
        queue.offer(Position.LEFT);
        queue.offer(Position.UP);
        queue.offer(Position.UP);
        queue.offer(Position.UP);
        queue.offer(Position.RIGHT);
        queue.offer(Position.RIGHT);
        queue.offer(Position.RIGHT);
        queue.offer(Position.RIGHT);
        queue.offer(Position.RIGHT);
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
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
        queue.offer(Position.DOWN);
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
