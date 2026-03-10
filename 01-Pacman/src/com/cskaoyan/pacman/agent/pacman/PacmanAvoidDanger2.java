package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.DangerNode;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.TreeSetUtil;
import com.cskaoyan.pacman.util.distance.Distance;
import com.cskaoyan.pacman.util.distance.ManhattanDistance;
import com.cskaoyan.pacman.util.food.FindFoodUtil;
import com.cskaoyan.pacman.util.search.AStarUtil;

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
public class PacmanAvoidDanger2 implements Agent {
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
        // 找到食物了
        Distance distance = new ManhattanDistance();
        // 考虑一下接下来怎么做

        double calculate = distance.calculate(pacmanCoordinate, ghostCoordinate);

        if (calculate < 3){
            // 躲避幽灵
            // 当前Pacman还能往哪个方向走(不撞墙)？ 每一个方向上 哪个位置离幽灵最远
            //                                 要不要考虑一下这个方向离食物是不是更远了
            List<Node> availableNodes = Calculation.findChildNodes(new Node(pacmanCoordinate), gameStatus.walls);
            TreeSet<DangerNode> treeSet = TreeSetUtil.initDangerNodeTreeSet();
            // 这个位置 是不是离幽灵更远
            //         是不是离食物更近
            for (Node availableNode : availableNodes) {
                // 找到 离幽灵更远，并且离食物更近的这个节点所对应的Position
                // 做个排序？ TreeSet 中的对象，要包含 能够排序的因素(幽灵的距离，食物的距离)，排序完所需要的信息(Postion)
                Position position = availableNode.position;
                double ghostDistance = distance.calculate(availableNode.coordinate, ghostCoordinate);
                double foodDistance = distance.calculate(availableNode.coordinate, foodCoordinate);
                // 优先比较幽灵距离，就是活着比吃饭重要
                treeSet.add(new DangerNode(position,ghostDistance,foodDistance ));
            }
            DangerNode selectedDangerNode = treeSet.pollFirst();
            Position position = selectedDangerNode.position; // 原理幽灵，靠近食物所需要的位置
            Queue<Position> queue = new LinkedList<>();
            queue.offer(position);
            return queue;
            // 找到下一步离幽灵更远的地方走
        }
        else {
            Node node = AStarUtil.find(pacmanCoordinate, foodCoordinate, gameStatus, distance);
            // 按照计划吃食物 => 走一步
            return Calculation.getFirstStepPositionByNode(node);
        }

    }
}
