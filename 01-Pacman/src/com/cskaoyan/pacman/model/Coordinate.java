package com.cskaoyan.pacman.model;

import com.cskaoyan.pacman.draw.Position;

/**
 * @ClassName Coordinate
 * @Version V1.0
 **/
public class Coordinate {

    public int x;

    public int y;

    public Coordinate(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Coordinate() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Coordinate that = (Coordinate) o;

        /*if (x != that.x) return false;
        return y == that.y;*/
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        int result = x;
        result = 31 * result + y;
        return result;
    }

    @Override
    public String toString() {
        return "Coordinate{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    public Coordinate nextCoordinate(Position position) {
        Coordinate nextCoordinate = new Coordinate();
        // 当前这个坐标和next坐标之间存在的联系，Position为RIGHT的话x+1，Position为LEFT的话x-1
        // Position为UP的话y+1，Position为DOWN的话y-1
        int nextX = 0;
        int nextY = 0;
        switch (position) {
            case RIGHT:
                nextX = x + 1;
                nextY = y;
                break;
            case LEFT:
                nextX = x - 1;
                nextY = y;
                break;
            case UP:
                nextX = x;
                nextY = y + 1;
                break;
            case DOWN:
                nextX = x;
                nextY = y - 1;
                break;
        }

        nextCoordinate.x = nextX;
        nextCoordinate.y = nextY;

        return nextCoordinate;
    }
}
