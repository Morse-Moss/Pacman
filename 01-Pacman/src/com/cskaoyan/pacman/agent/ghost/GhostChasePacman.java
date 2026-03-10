package com.cskaoyan.pacman.agent.ghost;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.TreeSetUtil;
import com.cskaoyan.pacman.util.distance.Distance;
import com.cskaoyan.pacman.util.distance.ManhattanDistance;

import java.util.*;

/**
 * 幽灵追逐Pacman
 * 在幽灵眼中Pacman是什么？ Pacman是它的食物
 * 让幽灵也享受一下AStar算法
 *
 * 核心思路：
 *  1. 获得幽灵坐标 gameStatus.ghost.coordinate
 *  2. 获得Pacman坐标 gameStatus.pacMan.coordinate
 *  3. 构造起始节点 new Node(ghostCoordinate,preCost=0,totalCost=distance(ghost,pacman))
 *  4. 构造一个排序容器 TreeSet<Node>
 *  5. 幽灵遍历过的节点的Set<Coordinate>
 *  6. 遍历
 *     a. treeSet.pollFirst() 获得totalCost最小的节点
 *     b. 如果是已经遍历过的节点，就跳过
 *     c. 如果不是遍历过的呢，假如set
 *     d. 判断是否是食物(pacman)
 *       (1) 如果是则停止
 *       (2) 如果不是食物，就继续遍历(找到它的子节点-> 放到队列中)
 */
public class GhostChasePacman implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        // 1. 获得幽灵坐标 gameStatus.ghost.coordinate
        Coordinate ghostCoordinate = gameStatus.ghost.coordinate;
        // 2. 获得Pacman坐标 gameStatus.pacMan.coordinate
        Coordinate pacmanCoordinate = gameStatus.pacMan.coordinate;

        // 计算距离 作为初始节点的totalCost
        Distance distance = new ManhattanDistance();
        double startDistance = distance.calculate(ghostCoordinate, pacmanCoordinate);

        // 3. 构造起始节点 new Node(ghostCoordinate,preCost=0,totalCost=distance(ghost,pacman))
        //                        pacman的A*方法放的是pacman的坐标
        Node startNode = new Node(ghostCoordinate,null,null,0,startDistance);

        // 4. 构造一个排序容器 TreeSet<Node>
        TreeSet<Node> treeSet = TreeSetUtil.initNodeTreeSet(); // 初始化TreeSet代码提取到工具类中

        // 5. 幽灵遍历过的节点的Set<Coordinate>
        Set<Coordinate> searchedCoordinates = new LinkedHashSet<>();
        // 把起始节点放入容器中，开始找Pacman
        treeSet.add(startNode);

        while (!treeSet.isEmpty()) {
            Node current = treeSet.pollFirst();
            if (searchedCoordinates.contains(current.coordinate)) {
                // 已经遍历过了，跳过
                continue;
            }else {
                // 没有遍历过，就放到Set中
                searchedCoordinates.add(current.coordinate);
            }
            // 判断是否是食物(pacman)
            if (current.coordinate.equals(pacmanCoordinate)) {
                // 根据节点找到幽灵向Pacman移动的方向队列
                // 一次性返回全部行进计划 -> 会导致幽灵呆呆的 -> 还在找Pacman之前的坐标
                //return Calculation.getQueueByEndNode(current);
                // 每次只给他返回 AStar路径中的第一步
                Queue<Position> queue = Calculation.getQueueByEndNode(current);
                // 从整个行进队列中拿到第一步
                Position firstStepPosition = queue.poll();
                queue.clear();
                queue.add(firstStepPosition);
                return queue;
            }else {
                // 不是食物，就继续找它的孩子节点
                List<Node> childNodes = Calculation.findChildNodesWithoutSearched(current, gameStatus,searchedCoordinates);
                // 维护preCost和totalCost
                int preCost = current.preCost + 1;
                for (Node childNode : childNodes) {
                    childNode.preCost = preCost;
                    double childDistance = distance.calculate(childNode.coordinate, pacmanCoordinate);
                    childNode.totalCost = preCost + childDistance;
                    treeSet.add(childNode);
                }
            }
        }

        return null;
    }
}
