package com.cskaoyan.pacman.util.distance;

import com.cskaoyan.pacman.model.Coordinate;

public class EuclideanDistance implements Distance{
    @Override
    public double calculate(Coordinate co1, Coordinate co2) {
        // 差值的平方 Math.pow
        double pow1 = Math.pow(co1.x - co2.x, 2);
        double pow2 = Math.pow(co1.y - co2.y, 2);
        // 求和 +
        double powSum = pow1 + pow2;
        // 开根号 Math.sqrt
        double result = Math.sqrt(powSum);
        return result;
    }
}
