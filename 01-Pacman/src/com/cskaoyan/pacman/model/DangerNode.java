package com.cskaoyan.pacman.model;

import com.cskaoyan.pacman.draw.Position;

public class DangerNode {
    public Position position;
    public double ghostDistance;
    public double foodDistance;

    public DangerNode(Position position, double ghostDistance, double foodDistance) {
        this.position = position;
        this.ghostDistance = ghostDistance;
        this.foodDistance = foodDistance;
    }

    @Override
    public String toString() {
        return "DangerNode{" +
                "position=" + position +
                ", ghostDistance=" + ghostDistance +
                ", foodDistance=" + foodDistance +
                '}';
    }
}
