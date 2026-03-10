package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.TreeSetUtil;
import com.cskaoyan.pacman.util.distance.Distance;
import com.cskaoyan.pacman.util.distance.ManhattanDistance;
import com.cskaoyan.pacman.util.food.FindFoodUtil;

import java.util.*;

/**
 * Pacman认为幽灵是危险的，所以他要躲避幽灵
 * Pacman的任务
 *  1. 吃食物
 *  2. 躲避幽灵
 *  if(不危险){
 *      按照计划吃食物
 *  }else{
 *     躲避幽灵(拉开和幽灵之间的距离)
 *  }
 *  问题：如何定义是危险的？  距离 比如 Pacman和幽灵之间的距离为3，就认为是危险的
 */
public class PacmanAvoidDanger implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        // Pacman的坐标
        Coordinate pacmanCoordinate = gameStatus.pacMan.coordinate;
        // 幽灵坐标
        Coordinate ghostCoordinate = gameStatus.ghost.coordinate;
        // 食物坐标
        Coordinate foodCoordinate = FindFoodUtil.getFoodCoordinateByBFS(gameStatus);

        // 主线任务找食物 -> 找食物过程中评估是否立即前往食物
        // Pacman每次让他走几步？ => 幽灵也走过一步，考虑一下把之前的方法封装一下
        TreeSet<Node> treeSet = TreeSetUtil.initNodeTreeSet();
        Distance distance = new ManhattanDistance();
        Node start = new Node(pacmanCoordinate, null, null, 0, distance.calculate(pacmanCoordinate, foodCoordinate));
        treeSet.add(start);

        Set<Coordinate> searchedCoordinates = new HashSet<>();

        while (!treeSet.isEmpty()) {
            Node current = treeSet.pollFirst();
            if (searchedCoordinates.contains(current.coordinate)){
                continue;
            }else {
                searchedCoordinates.add(current.coordinate);
            }
            if (current.coordinate.equals(foodCoordinate)){
                // todo: 找到食物节点，我们要考虑一下 先吃食物还是先逃命
            }else {
                List<Node> childNodes = Calculation.findChildNodesWithoutSearched(current, gameStatus, searchedCoordinates);
                int preCost = current.preCost + 1;
                for (Node childNode : childNodes) {
                    childNode.preCost = preCost;
                    double childNodeDistance = distance.calculate(childNode.coordinate, foodCoordinate);
                    childNode.totalCost = preCost + childNodeDistance;
                    treeSet.add(childNode);
                }
            }
        }


        return null;
    }
}
