package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.distance.ManhattanDistance;
import com.cskaoyan.pacman.util.food.FindFoodUtil;
import com.cskaoyan.pacman.util.search.AStarUtil;

import java.util.Queue;

public class PacmanAStar2 implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        // fromCoordinate:Pacman的坐标
        // toCoordinate:食物的坐标
        Coordinate pacmanCoordinate = gameStatus.pacMan.coordinate;
        Coordinate foodCoordinate = FindFoodUtil.getFoodCoordinateByBFS(gameStatus);
        // 食物节点
        Node node = AStarUtil.find(pacmanCoordinate, foodCoordinate, gameStatus, new ManhattanDistance());
        if (node != null) {
            // 从初始节点到当前节点的Position队列
            Queue<Position> queue = Calculation.getQueueByEndNode(node);
            return queue;
        }
        return null;
    }
}
