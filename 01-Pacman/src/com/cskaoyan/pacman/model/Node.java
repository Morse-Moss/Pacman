package com.cskaoyan.pacman.model;

import com.cskaoyan.pacman.draw.Position;

/**
 * @ClassName Node
 * @Version V1.0
 **/
public class Node {

    public Coordinate coordinate;

    public Node preNode;

    public Position position;

    public int preCost; // 已经投入的成本(沉没成本)
    public double totalCost; // 总的预估成本 欧式距离(勾股定理)计算的值是小数

    public Node(Coordinate coordinate) {
        this.coordinate = coordinate;
    }

    public Node(Coordinate coordinate, Node preNode, Position position) {
        this.coordinate = coordinate;
        this.preNode = preNode;
        this.position = position;
    }

    public Node(Coordinate coordinate, Node preNode, Position position, int preCost, double totalCost) {
        this.coordinate = coordinate;
        this.preNode = preNode;
        this.position = position;
        this.preCost = preCost;
        this.totalCost = totalCost;
    }

    @Override
    public String toString() {
        return "Node{" +
                "coordinate=" + coordinate +
                ", preNode=" + preNode +
                ", position=" + position +
                ", preCost=" + preCost +
                ", totalCost=" + totalCost +
                '}';
    }
}
