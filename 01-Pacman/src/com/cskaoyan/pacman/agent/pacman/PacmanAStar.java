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
import com.cskaoyan.pacman.util.search.BfsUtil;
import com.cskaoyan.pacman.util.search.DfsUtil;

import java.util.*;

/**
 * 思路：
 * 1. Pacman的起始坐标 gameStatus.pacMan.coordinate
 *      -> 起始节点Node(preCost=0,totalCost=distance.calculate(pacman坐标,食物坐标))
 * 2. 提供食物坐标(可以根据boolean[][] gameStatus.foods来获取)
 *      -> 起始位置和遍历节点 相较于食物未来可能产生的花费 distance
 *      -> totalCost = preCost + distance
 *      -> preCost 每个孩子节点的preCost都是父节点的preCost+1
 *      -> 找到孩子节点时候记得维护preCost
 * 3. 提供一个能够给节点排序的容器
 *      -> totalCost小的优先出
 *      -> totalCost相同的话preCost大的优先出
 *      -> TreeSet通过Comparator来实现排序
 * 4. 准备遍历
 *      a. 起始节点放到TreeSet中
 *      b. 遍历过的节点提供一个Set<Coordinate>,避免重复遍历
 * 5. 执行遍历
 *      a. 从TreeSet中取出第一个节点(totalCost最小的,preCost在totalCost一致的情况下最大的)
 *          -> TreeSet已经排好序了，直接使用pollFirst()方法即可
 *      b. 判断这个节点前面有没有遍历过，Set<Coordinate>
 *          -> 没有遍历过，将这个节点的坐标放到Set<Coordinate>中
 *          -> 遍历过，跳过这个节点 continue;
 *      c. 判断这个节点是否是食物节点
 *          -> 是食物节点Node，结束遍历 -> 通过这个Node生成一个Queue<Position>
 *          -> 不是食物节点Node
 *           (1) 找到当前节点的孩子节点
 *           (2) preCost和totalCost要做计算
 *           (3) 将孩子节点放到TreeSet中(自动排序)
 *
 *
 */
public class PacmanAStar implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        // 1获取Pacman的坐标
        Coordinate pacmanCoordinate = gameStatus.pacMan.coordinate;
        // 2获取食物坐标
        //Coordinate foodCoordinate = getFoodCoordinate(gameStatus);
        Coordinate foodCoordinate = getFoodCoordinateByBFS(gameStatus);

        Distance distance = new ManhattanDistance();
        // 计算Pacman和食物的起始距离
        double startDistance = distance.calculate(pacmanCoordinate, foodCoordinate);

        // 1准备起始节点 -> 起始节点的preCost=0,totalCost=preCost+distance = startDistance
        Node startNode = new Node(pacmanCoordinate,null,null,0,startDistance);

        // 3能够排序的容器
        TreeSet<Node> treeSet = TreeSetUtil.initNodeTreeSet();
        /*TreeSet<Node> treeSet = new TreeSet<>(new Comparator<Node>() {
            // 根据node的totalCost进行排序的treeSet
            // totalCost值小的排在前面
            // 如果totalCost相同,preCost值大的放在前面
            @Override
            public int compare(Node n1, Node n2) {
                double diff = n1.totalCost - n2.totalCost;
                if (diff == 0) {
                    diff = n2.preCost - n1.preCost;
                }
                return diff > 0 ? 1 : -1;
            }
        });*/

        // 4a将起始节点放到treeSet中
        treeSet.add(startNode);
        // 4b准备一个Set<Coordinate>，用来存放已经遍历过的节点 -> 坐标点在地图上也会以黄色形式呈现
        gameStatus.pacMan.pacmanTraversedNodes = new LinkedHashSet<>();

        // 5执行遍历
        while (!treeSet.isEmpty()) {
            // 5a从treeSet中取出第一个节点
            Node current = treeSet.pollFirst(); // 当前TreeSet中所有的节点中totalCost最小的
            // 5b判断这个节点前面有没有遍历过 -> Set<Coordinate>中是否包含当前节点的坐标
            Coordinate currentCoordinate = current.coordinate;
            if (gameStatus.pacMan.pacmanTraversedNodes.contains(currentCoordinate)){
                // 跳过
                continue;
            }else {
                // 添加进来
                gameStatus.pacMan.pacmanTraversedNodes.add(currentCoordinate);
            }
            // 判断是否找到食物(currentCoordinate.equals(foodCoordinate))
            if (currentCoordinate.equals(foodCoordinate)){
                // 找到了
                // 结束遍历
                // 基于Node生成Queue<Position>
                // 基于食物节点，找到从开始节点到食物节点的方向队列
                Queue<Position> routerPlan = Calculation.getQueueByEndNode(current);
                return routerPlan;// 中断遍历
            }else {
                // 继续找到当前节点的孩子节点 -> 是不是找了回头路
                //                        -> 也没关系，Set<Coordinate> pacmanTraversedNodes保证这个节点在遍历过程中不会重复使用
                //                        -> totalCost小的优先出
                //                        -> 找孩子的时候，如果已经遍历过了，就不作为孩子
                List<Node> childNodes = Calculation.findChildNodesWithoutSearched(current, gameStatus);
                // 维护preCost和totalCost
                // 计算preCost
                int preCost = current.preCost + 1; // 当前节点的所有孩子节点的preCost都是同一个值
                for (Node childNode : childNodes) {
                    childNode.preCost = preCost;
                    // 计算totalCost = preCost + distance(当前孩子节点和食物之间的距离)
                    Coordinate childCoordinate = childNode.coordinate;
                    double childFoodDistance = distance.calculate(childCoordinate, foodCoordinate);
                    childNode.totalCost = preCost + childFoodDistance;
                    // 添加到TreeSet中
                    treeSet.add(childNode);
                }
            }
        }
        return null;
    }

    // 借助于双重for循环找到食物的坐标
    private Coordinate getFoodCoordinate(GameStatus gameStatus) {
        Coordinate coordinate = null;
        boolean[][] foods = gameStatus.foods;
        // 遍历二维数组，foods[x][y] = true的时候代表这里有食物，食物的坐标就是(x,y)
        for (int x = 0; x < foods.length; x++) {
            for (int y = 0; y < foods[x].length; y++) {
                if(foods[x][y]){
                    coordinate = new Coordinate(x,y);
                    return coordinate;
                }
            }
        }
        return coordinate;
    }
    // 通过广度优先遍历找食物节点
    private Coordinate getFoodCoordinateByBFS(GameStatus gameStatus) {
        // 之前把广度优先遍历的代码提取了，提取到工具类里
        Node foodNode = BfsUtil.getNode(gameStatus,false);
        return foodNode.coordinate;
    }

    // 深度优先遍历找食物节点
    private Coordinate getFoodCoordinateByDFS(GameStatus gameStatus) {
        return DfsUtil.getNode(gameStatus).coordinate;
    }

}
