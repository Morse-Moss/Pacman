package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 获取getPlan()方法的执行计划 -> 根据这个计划来移动pacman
 * 我们只写了两个RIGHT,为啥一直移动？
 * 当getPlan方法返回的队列，执行完成之后，会继续从getPlan方法中获取新的执行计划
 * while循环 -> 不断的从getPlan方法中获取新的执行计划
 *
 */
public class PacmanRightRight implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        // linkedList是一个链表(可以当队列来用，也可以当栈来用) -> 双向链表
        // 后续我们的代码开发过程中，就会使用LinkedList来当做是栈和队列来使用
        Queue<Position> queue = new LinkedList<>();
        queue.add(Position.RIGHT);
        queue.add(Position.RIGHT);
        queue.add(Position.RIGHT);
        queue.add(Position.RIGHT);
        queue.add(Position.RIGHT);
        queue.add(Position.RIGHT);
        queue.add(Position.RIGHT);
        //queue.add(Position.RIGHT);
        return queue;
    }
}
