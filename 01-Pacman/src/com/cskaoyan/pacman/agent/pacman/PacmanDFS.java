package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.PositionUtil;

import java.util.*;

/**
 * 深度优先遍历DFS
 * 关注的问题：
 *   1. 找到当前节点的子节点 -> 当前节点的坐标和上下左右四个位置，就可以确定接下来可以走的节点(墙我们不要)
 *                        -> 根据节点坐标就可以创建节点 -> 包含坐标和Position信息，以及前一个节点的信息
 *                        Node中存储Position和preNode还有坐标信息
 *   2. 找节点过程中，如果是已经遍历过的节点，我们不要重复遍历
 *                       保存遍历过的节点的坐标，如果发现有相同坐标的节点(equals)，就跳过
 *                       使用什么来保存 -> 使用什么来保存不重复的值 -> 可以使用Set集合 -> Set<Coordinate>
 *   3. 如何保证是深度优先遍历？
 *         借助于栈来完成深度优先遍历 -> 什么入栈，什么出栈
 *         while(栈不为空){
 *             出栈
 *             当前出栈的节点找到食物，就不继续找了，当前节点可以用于路径规划
 *             找到子节点，把子节点丢到栈里
 *         }
 */
public class PacmanDFS implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        // 1. Pacman所在的位置就是起始节点(没有前置节点)
        Coordinate pacmanCoordinate = gameStatus.pacMan.coordinate;
        Node startNode = new Node(pacmanCoordinate);

        // 2. 保证不重复遍历 Set -> 已经重写过equals方法，可以直接做值的比较
        Set<Coordinate> searchedCoordinateSet = new HashSet<>();

        // 3. 利用栈来完成深度优先遍历(LinkedList既可以作为队列，也可以作为栈来使用)
        LinkedList<Node> stack = new LinkedList<>();
        //    初始节点放到栈中，保证遍历能够开始
        stack.push(startNode);


        gameStatus.pacMan.pacmanTraversedNodes = new LinkedHashSet<>();

        while (!stack.isEmpty()) {
            // 从栈中弹出节点
            Node current = stack.pop();

            gameStatus.pacMan.pacmanTraversedNodes.add(current.coordinate);

            // 如果是已经遍历过的节点，就跳过;如果不是遍历过的呢？不走回头路
            if (searchedCoordinateSet.contains(current.coordinate)){
                continue;
            }else {
                searchedCoordinateSet.add(current.coordinate);
            }

            // 如果是食物，则停止 -> boolean[][] gameStatus.foods
            // gameStatus.foods[x][y] == true说明坐标x,y位置是食物
            if (gameStatus.foods[current.coordinate.x][current.coordinate.y]){ // 当前节点坐标对应的foods位置的值是否为true
                //返回节点Node -> 生成一个Queue<Position>
                //current就可以生成一个Queue<Position>
                // 通过食物节点，输出从头结点到食物节点之间的路径
                Queue<Position> routerPlan = Calculation.getQueueByEndNode(current);
                return routerPlan;
            }else {// 如果不是食物，就继续遍历(找到它的子节点-> 放到栈中)
                List<Node> childNodes = Calculation.findChildNodes(current, gameStatus.walls);// 孩子节点 -> 根据当前的坐标来找孩子节点(不撞墙 randomMovePro)
                // 放入到栈中
                for (Node childNode : childNodes) {
                    stack.push(childNode);
                }
            }
        }


        return null;
    }

    /*private List<Node> findChildNodes(Node current,boolean[][] walls) {
        // 孩子节点对应的方位，对应的坐标
        // 前面用过这样的List，现在又用了，那么可以复用
        //List<Position> positions = Arrays.asList( Position.LEFT,Position.UP,  Position.DOWN,Position.RIGHT);
        List<Position> positions = PositionUtil.allPositions();
        Coordinate currentCoordinate = current.coordinate;

        List<Node> childNodes = new ArrayList<>();

        for (Position position : positions) {
            // 相较于当前节点指定位置的坐标 -> 孩子节点的坐标 比如 coordinate(4,3) Position.UP -> coordinate(4,4)
            Coordinate childCoordinate = currentCoordinate.nextCoordinate(position);
            // 找下一任的时候，不找墙，避开墙
            if (walls[childCoordinate.x][childCoordinate.y]) {
                continue;
            }

            // 当前节点，作为孩子(下一个)节点的前置节点
            // 找到了下一任，这一任就变前任
            // 构造孩子节点
            Node childNode = new Node(childCoordinate, current, position);
            childNodes.add(childNode);
        }


        return childNodes;
    }

    private Queue<Position> getQueueByEndNode(Node node) {
        // end -> step2 -> step1 -> start
        // →      →        ↑
        // 希望获得的顺序 ↑→→ 遍历顺序和方向顺序是相反的 -> 先遍历的end节点，我们希望它的Position最后出现
        // 先遍历后处理   栈
        LinkedList<Position> stack = new LinkedList();
        Node tmp = node;
        while (tmp.preNode != null) {
            stack.push(tmp.position);
            tmp = tmp.preNode;
        }
        return stack;
    }*/
}
