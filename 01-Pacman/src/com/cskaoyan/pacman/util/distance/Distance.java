package com.cskaoyan.pacman.util.distance;

import com.cskaoyan.pacman.model.Coordinate;

/**
 * 分别提供曼哈顿距离的计算和欧式距离计算的实现类
 * 多态
 */
public interface Distance {

    // 计算两个坐标之间的距离
    double calculate(Coordinate co1, Coordinate co2);
}
