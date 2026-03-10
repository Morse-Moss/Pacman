package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 随机移动而不撞墙
 * 探索：Pacman移动路径问题
 */
public class PacmanRandomMoveAvoidWall implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        LinkedList<Position> queue = new LinkedList<>();

        // 判断当前位置Pacman可以往哪里走，找一个上下左右的子集
        // 根据上下左右是否有墙，从上下左右里找到可以走的方向
        // 要判断墙，坐标是什么，walls[x][y] = true 表示有墙

        // pacman的坐标 -> 拿到它的上下左右四个方位的坐标 -> 判断是否有墙
        Coordinate coordinate = gameStatus.pacMan.coordinate;
        // 上
        Coordinate up = new Coordinate(coordinate.x, coordinate.y + 1);
        // 下
        Coordinate down = new Coordinate(coordinate.x, coordinate.y - 1);
        // 左
        Coordinate left = new Coordinate(coordinate.x - 1, coordinate.y);
        // 右
        Coordinate right = new Coordinate(coordinate.x + 1, coordinate.y);

        ArrayList<Position> availablePosition = new ArrayList<>();
        if (gameStatus.walls[up.x][up.y] == false) {
            availablePosition.add(Position.UP);
        }
        if (gameStatus.walls[down.x][down.y] == false) {
            availablePosition.add(Position.DOWN);
        }
        if (gameStatus.walls[left.x][left.y] == false) {
            availablePosition.add(Position.LEFT);
        }
        if (gameStatus.walls[right.x][right.y] == false) {
            availablePosition.add(Position.RIGHT);
        }

        // 从availablePosition中随机找一个方向
        int random = (int) (Math.random() * availablePosition.size());
        queue.offer(availablePosition.get(random));


        return queue;// routerPlan
    }
}
