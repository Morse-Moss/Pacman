package com.cskaoyan.pacman.agent;

import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.Queue;

/**
 * Agent -> 代理
 *       -> 用来获取执行计划   getPlan() -> Queue<Position>
 *                                        队列 -> Pacman的行动动作
 *       比如想让Pacman往右走两步 -> queue.offer(Position.RIGHT); queue.offer(Position.RIGHT);
 * Pacman的移动由getPlan()方法决定
 */
public interface Agent {

    Queue<Position> getPlan(GameStatus gameStatus);
}
