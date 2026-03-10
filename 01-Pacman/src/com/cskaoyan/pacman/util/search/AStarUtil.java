package com.cskaoyan.pacman.util.search;

import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.TreeSetUtil;
import com.cskaoyan.pacman.util.distance.Distance;
import com.cskaoyan.pacman.util.distance.ManhattanDistance;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class AStarUtil {
    // 1. Pacman找食物 和 幽灵找Pacman

    // 需要 开始位置的坐标和结束位置的坐标
    //
    public static Node find(Coordinate fromCoordinate, Coordinate toCoordinate, GameStatus gameStatus, Distance distance) {
        // 初始节点
        //double startDistance = distance.calculate(fromCoordinate, toCoordinate);
        Node startNode = new Node(fromCoordinate, null, null, 0, 0);
        // 准备一个容器 -> 用来存放已经遍历过的节点
        Set<Coordinate> searchedCoordinates = new HashSet<>();
        // 准备容器，把起始节点放进去
        TreeSet<Node> treeSet = TreeSetUtil.initNodeTreeSet();
        treeSet.add(startNode);

        while (!treeSet.isEmpty()) {
            Node current = treeSet.pollFirst();
            Coordinate currentCoordinate = current.coordinate;
            if (searchedCoordinates.contains(currentCoordinate)) {
                continue;
            }else {
                searchedCoordinates.add(currentCoordinate);
            }
            // 如果吃到食物 当前节点的坐标和toCoordinate相同,找到节点了
            if (currentCoordinate.equals(toCoordinate)) {
                // todo: 返回什么？
                // 如果是Pacman吃食物，返回的是完整的行进队列 Queue<Position> 通过current
                // 如果是幽灵找Pacman，返回的行进队列中最前面的这个方向 Queue<Position> 也可以通过current获得
                return current;
            }else {
                // 找当前节点的孩子节点
                List<Node> childNodes = Calculation.findChildNodesWithoutSearched(current, gameStatus,searchedCoordinates);
                // 更新孩子节点的preCost和totalCost
                int preCost = current.preCost + 1;
                for (Node childNode : childNodes) {
                    childNode.preCost = preCost;
                    double childDistance = distance.calculate(childNode.coordinate, toCoordinate);
                    childNode.totalCost = preCost + childDistance;
                    treeSet.add(childNode);
                }
            }
        }
        return null;
    }
}
