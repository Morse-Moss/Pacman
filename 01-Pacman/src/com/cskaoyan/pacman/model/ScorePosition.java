package com.cskaoyan.pacman.model;

import com.cskaoyan.pacman.draw.Position;

/**
 * 封装得分和位置 -> 用于极小化极大算法 做选择的
 * TreeSetUtil中增加一个ScorePosition的排序TreeSet初始化方法
 */
public class ScorePosition {
    public int score; // 用来做排序
    public Position position; // 记录得分对应的位置信息

    public ScorePosition() {
    }

    public ScorePosition(int score, Position position) {
        this.score = score;
        this.position = position;
    }
}
