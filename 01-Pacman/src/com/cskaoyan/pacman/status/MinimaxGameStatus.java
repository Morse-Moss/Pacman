package com.cskaoyan.pacman.status;

import com.cskaoyan.pacman.model.Coordinate;

/**
 * 仅仅封装用于minimax算法 所需要的信息 -> 用来计算得分的
 *                                     得分是为了获得移动方位的
 */
public class MinimaxGameStatus {
    public boolean[][] foods;
    // public boolean[][] walls; // 可以封装也可以不封装，不管怎么遍历，墙是不变
    public Coordinate pacmanCoordinate;
    public Coordinate ghostCoordinate;
}
