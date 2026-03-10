package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 通过键盘手动控制Pacman的移动
 * 1. 按了键会发生什么，根据发生的事，将其按键同步到这个PacmanManual中的getPlan里
 *
 *
 * 小结：
 *  1. GameFrame(extends JFrame)中增加监听器(addKeyListener)
 *  2. 创建监听器(implements KeyListener),监听器要通过GameStatus进行和agent的操作共享
 *  3. 增加GameStatus成员变量(有参构造方法或set方法给gameStatus赋值),GameStatus的值来源于GameFrame
 *  4. 监听器keyPressed方法，要将按键信息同步给GameStatus -> GameStatus中创建了一个键盘队列(用来记录按键信息)
 *  5. keyEvent.getKeyCode区分不同的按键，将对应的Position放入到共享的GameStatus的keyBoardQueue队列中
 *  6. Agent的getPlan方法，能够通过GameStatus拿到按键队列，将按键队列中的值提供给Agent
 *  7. 可以写if，也可以写while，将按键队列中的值都拿给Agent
 */
public class PacmanManual implements Agent {
    // 想要获取keyPressed方法中的按键，就需要把值给传过来
    // getPlan方法形参只有gameStatus，没有按键，通过gameStatus把按键给传过来
    // keyPressed方法和getPlan方法中使用的是同一个gameStatus对象
    // 目前keyPressed方法以及所在的类中没有gameStatus对象（1. 提供一个 2. 获取一个）
    // 当queue中的位置移动完成之后，还会执行getPlan方法，获得执行计划
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        LinkedList<Position> queue = new LinkedList<>();
        // 把键盘队列里的值都拿出来，作为行进计划
        LinkedList<Position> keyBoardQueue = gameStatus.keyBoardQueue;
        /*if (!keyBoardQueue.isEmpty()) {
            queue.addAll(keyBoardQueue); // keyBoardQueue中的值都拿出来，放到queue中
            // keyBoardQueue清空
            keyBoardQueue.clear();
        } // 或者写while循环，将keyBoardQueue队列中的值都拿给queue*/
        while (!keyBoardQueue.isEmpty()) {
            queue.offer(keyBoardQueue.poll());
        }
        return queue;
    }
}
