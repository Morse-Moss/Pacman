package com.cskaoyan.pacman.util.gamestatus;

import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.status.MinimaxGameStatus;

public class MinimaxGameStatusUtil {

    public static MinimaxGameStatus next(MinimaxGameStatus gameStatus, Coordinate coordinate,Move move){
        MinimaxGameStatus nextGameStatus = new MinimaxGameStatus();
        // 创建食物副本
        nextGameStatus.foods = new boolean[gameStatus.foods.length][gameStatus.foods[0].length];
        for (int x = 0; x < gameStatus.foods.length; x++) {
            for (int y = 0; y < gameStatus.foods[0].length; y++) {
                nextGameStatus.foods[x][y] = gameStatus.foods[x][y];
            }
        }
        if (move == Move.PACMAN){
            nextGameStatus.pacmanCoordinate = coordinate;
            nextGameStatus.ghostCoordinate = gameStatus.ghostCoordinate;
            // 食物被吃掉
            nextGameStatus.foods[coordinate.x][coordinate.y] = false;
        }else {
            nextGameStatus.pacmanCoordinate = gameStatus.pacmanCoordinate;
            nextGameStatus.ghostCoordinate = coordinate;
        }

        return nextGameStatus;
    }

    // 通过GameStatus创建一个MinimaxGameStatus对象 -> 第一次调用max方法需要使用
    public static MinimaxGameStatus getMinimaxGameStatus(GameStatus gameStatus){
        MinimaxGameStatus minimaxGameStatus = new MinimaxGameStatus();
        minimaxGameStatus.foods = new boolean[gameStatus.foods.length][gameStatus.foods[0].length];
        for (int x = 0; x < gameStatus.foods.length; x++) {
            for (int y = 0; y < gameStatus.foods[0].length; y++) {
                minimaxGameStatus.foods[x][y] = gameStatus.foods[x][y];
            }
        }
        minimaxGameStatus.pacmanCoordinate = gameStatus.pacMan.coordinate;

        // 处理 ghost 可能为 null 的情况
        if (gameStatus.ghost != null) {
            minimaxGameStatus.ghostCoordinate = gameStatus.ghost.coordinate;
        } else if (gameStatus.ghostList != null && !gameStatus.ghostList.isEmpty()) {
            minimaxGameStatus.ghostCoordinate = gameStatus.ghostList.get(0).coordinate;
        } else {
            // 如果没有 ghost，使用一个默认坐标（地图外）
            minimaxGameStatus.ghostCoordinate = new Coordinate(-1, -1);
        }

        return minimaxGameStatus;
    }

    public static int findAvailableFoodCount(MinimaxGameStatus gameStatus){
        int count = 0;
        for (int x = 0; x < gameStatus.foods.length; x++) {
            for (int y = 0; y < gameStatus.foods[0].length; y++) {
                if (gameStatus.foods[x][y]){
                    count++;
                }
            }
        }
        return count;
    }
}
