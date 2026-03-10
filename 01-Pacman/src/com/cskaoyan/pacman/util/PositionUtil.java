package com.cskaoyan.pacman.util;

import com.cskaoyan.pacman.draw.Position;

import java.util.ArrayList;
import java.util.List;

public class PositionUtil {
    private static List<Position> allPositions = new ArrayList<>();
    static {
        allPositions.add(Position.UP);
        allPositions.add(Position.LEFT);
        allPositions.add(Position.RIGHT);
        allPositions.add(Position.DOWN);
    }
    // 增加一个方法，能够返回所有的Position

    public static List<Position> allPositions(){
        return allPositions;
    }
}
