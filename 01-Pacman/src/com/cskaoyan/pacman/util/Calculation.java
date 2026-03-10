package com.cskaoyan.pacman.util;


import com.cskaoyan.pacman.config.GameParameter;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;

import java.util.*;

/**
 * @ClassName Calculation
 * @Version V1.0
 **/
public class Calculation {

    public static Coordinate getCoordinate(Coordinate coordinate, Position direction) {
        int x = coordinate.x;
        int y = coordinate.y;
        Coordinate nextCoordinate = null;
        switch (direction){
            case LEFT:
                nextCoordinate = new Coordinate(x - 1, y);
                break;
            case RIGHT:
                nextCoordinate = new Coordinate(x + 1, y);
                break;
            case UP:
                nextCoordinate = new Coordinate(x, y + 1);
                break;
            case DOWN:
                nextCoordinate = new Coordinate(x, y - 1);
                break;
            case STOP:
                nextCoordinate = new Coordinate(x, y);
                break;
            default:
        }
        return nextCoordinate;
    }

    public static List<Node> findChildNodes(Node current,boolean[][] walls) {
        // 孩子节点对应的方位，对应的坐标
        // 前面用过这样的List，现在又用了，那么可以复用
        List<Position> positions = PositionUtil.allPositions();
        Coordinate currentCoordinate = current.coordinate;

        List<Node> childNodes = new ArrayList<>();

        for (Position position : positions) {
            // 相较于当前节点指定位置的坐标 -> 孩子节点的坐标 比如 coordinate(4,3) Position.UP -> coordinate(4,4)
            Coordinate childCoordinate = currentCoordinate.nextCoordinate(position);
            // 边界检查：确保坐标在有效范围内
            if (childCoordinate.x < 0 || childCoordinate.x >= walls.length ||
                childCoordinate.y < 0 || childCoordinate.y >= walls[0].length) {
                continue;
            }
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
    public static List<Node> findChildNodesWithoutSearched(Node current,GameStatus gameStatus) {
        // 孩子节点对应的方位，对应的坐标
        // 前面用过这样的List，现在又用了，那么可以复用
        List<Position> positions = Arrays.asList(Position.UP, Position.RIGHT, Position.DOWN, Position.LEFT);
        Coordinate currentCoordinate = current.coordinate;

        List<Node> childNodes = new ArrayList<>();

        for (Position position : positions) {
            // 相较于当前节点指定位置的坐标 -> 孩子节点的坐标 比如 coordinate(4,3) Position.UP -> coordinate(4,4)
            Coordinate childCoordinate = currentCoordinate.nextCoordinate(position);
            // 边界检查：确保坐标在有效范围内
            if (childCoordinate.x < 0 || childCoordinate.x >= gameStatus.walls.length ||
                childCoordinate.y < 0 || childCoordinate.y >= gameStatus.walls[0].length) {
                continue;
            }
            // 找下一任的时候，不找墙，避开墙
            if (gameStatus.walls[childCoordinate.x][childCoordinate.y]) {
                continue;
            }

            //如果这个节点坐标在前面已经遍历过，就不作为当前节点的孩子节点
            // gameStatus.pacMan.pacmanTraversedNodes 保存的是前面遍历过的点的坐标
            if (gameStatus.pacMan.pacmanTraversedNodes.contains(childCoordinate)){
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

    // 相较于上面的方法做了些改动-> 遍历过的节点，我们传进来
    // Set<Coordinate> searchedCoordinates
    public static List<Node> findChildNodesWithoutSearched(Node current,GameStatus gameStatus,Set<Coordinate> searchedCoordinates) {
        // 孩子节点对应的方位，对应的坐标
        // 前面用过这样的List，现在又用了，那么可以复用
        List<Position> positions = Arrays.asList(Position.UP, Position.RIGHT, Position.DOWN, Position.LEFT);
        Coordinate currentCoordinate = current.coordinate;

        List<Node> childNodes = new ArrayList<>();

        for (Position position : positions) {
            // 相较于当前节点指定位置的坐标 -> 孩子节点的坐标 比如 coordinate(4,3) Position.UP -> coordinate(4,4)
            Coordinate childCoordinate = currentCoordinate.nextCoordinate(position);
            // 边界检查：确保坐标在有效范围内
            if (childCoordinate.x < 0 || childCoordinate.x >= gameStatus.walls.length ||
                childCoordinate.y < 0 || childCoordinate.y >= gameStatus.walls[0].length) {
                continue;
            }
            // 找下一任的时候，不找墙，避开墙
            if (gameStatus.walls[childCoordinate.x][childCoordinate.y]) {
                continue;
            }


            if (searchedCoordinates.contains(childCoordinate)){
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


    public static Queue<Position> getQueueByEndNode(Node node) {
        // end -> step2 -> step1 -> start
        // →      →        ↑
        // 希望获得的顺序 ↑→→ 遍历顺序和方向顺序是相反的 -> 先遍历的end节点，我们希望它的Position最后出现
        // 先遍历后处理   队列
        LinkedList<Position> stack = new LinkedList();
        Node tmp = node;
        while (tmp.preNode != null) {
            stack.push(tmp.position);
            tmp = tmp.preNode;
        }
        return stack;
    }

    // 幽灵要追Pacman只走一步
    // Pacman要考虑吃食物还是躲避幽灵，每次也只走一步
    public static Queue<Position> getFirstStepPositionByNode(Node node) {
        Queue<Position> queue = getQueueByEndNode(node);
        Position firstStepPosition = queue.poll();// 获得行进队列中的第一个Position
        queue.clear();                            // 其他所有的Position都清掉
        queue.offer(firstStepPosition);           // 只留下第一个Position
        return queue;
    }



    // 方法的重载 -> 方法名一样，参数列表不一样
    public static List<Node> findChildNodes(Coordinate coordinate,boolean[][] walls) {
        // 孩子节点对应的方位，对应的坐标
        // 前面用过这样的List，现在又用了，那么可以复用
        List<Position> positions = PositionUtil.allPositions();


        List<Node> childNodes = new ArrayList<>();

        for (Position position : positions) {
            // 相较于当前节点指定位置的坐标 -> 孩子节点的坐标 比如 coordinate(4,3) Position.UP -> coordinate(4,4)
            Coordinate childCoordinate = coordinate.nextCoordinate(position);
            // 边界检查：确保坐标在有效范围内
            if (childCoordinate.x < 0 || childCoordinate.x >= walls.length ||
                childCoordinate.y < 0 || childCoordinate.y >= walls[0].length) {
                continue;
            }
            // 找下一任的时候，不找墙，避开墙
            if (walls[childCoordinate.x][childCoordinate.y]) {
                continue;
            }

            // minimax算法中，节点不需要成链
            Node childNode = new Node(childCoordinate, null, position);
            childNodes.add(childNode);
        }


        return childNodes;
    }

}
