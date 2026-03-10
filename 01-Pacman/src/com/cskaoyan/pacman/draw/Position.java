package com.cskaoyan.pacman.draw;

/**
 * @ClassName Position
 * @Version V1.0
 * Position.LEFT,Position.RIGHT,Position.UP,Position.DOWN,Position.STOP
 * 单例(每次获取都是同一个实例) -> 直接使用等于来做判断
 * 枚举主要是用来做判断，赋值之后然后做判断
 **/
public enum Position {
    LEFT, RIGHT, UP, DOWN, STOP
}
