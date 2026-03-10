package com.cskaoyan.pacman.util.search;

import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;

import java.util.*;

/**
 * 队列 offer poll
 */
public class BfsUtil {
    public static Queue<Position> getPositions(GameStatus gameStatus) {
        Node node = getNode(gameStatus,false);
        if (node != null) {
            return Calculation.getQueueByEndNode(node);
        }
        return null;
    }
    public static Node getNode(GameStatus gameStatus,boolean recordTraversedNodes) {
        // 1. Pacman所在的位置就是起始节点(没有前置节点)
        Coordinate pacmanCoordinate = gameStatus.pacMan.coordinate;
        Node startNode = new Node(pacmanCoordinate);

        // 2. 保证不重复遍历 Set -> 已经重写过equals方法，可以直接做值的比较
        Set<Coordinate> searchedCoordinateSet = new HashSet<>();

        // 3. 利用队列来完成广度优先遍历(LinkedList既可以作为队列，也可以作为队列来使用)
        LinkedList<Node> queue = new LinkedList<>();
        //    初始节点放到队列中，保证遍历能够开始
        queue.offer(startNode);

        // Pacman曾经遍历过的节点着色
        if (recordTraversedNodes){
            gameStatus.pacMan.pacmanTraversedNodes = new LinkedHashSet<>();
        }


        while (!queue.isEmpty()) {
            // 从队列中弹出节点
            Node current = queue.poll();
            if (recordTraversedNodes) {
                gameStatus.pacMan.pacmanTraversedNodes.add(current.coordinate);
            }
            // 如果是已经遍历过的节点，就跳过;如果不是遍历过的呢？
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
                return current;
            }else {// 如果不是食物，就继续遍历(找到它的子节点-> 放到队列中)
                List<Node> childNodes = Calculation.findChildNodes(current, gameStatus.walls);// 孩子节点 -> 根据当前的坐标来找孩子节点(不撞墙 randomMovePro)
                // 放入到队列中
                for (Node childNode : childNodes) {
                    queue.offer(childNode);
                }
            }
        }
        return null;
    }
}
