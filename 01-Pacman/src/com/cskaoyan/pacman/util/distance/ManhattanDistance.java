package com.cskaoyan.pacman.util.distance;

import com.cskaoyan.pacman.model.Coordinate;

public class ManhattanDistance implements Distance{
    @Override
    public double calculate(Coordinate co1, Coordinate co2) {
        // 坐标x 的差值的绝对值 + 坐标y的差值的绝对值
        // Math.abs
        return Math.abs(co1.x - co2.x) + Math.abs(co1.y - co2.y);
    }
}
