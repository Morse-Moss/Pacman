package com.cskaoyan.pacman.util.gamestatus;

import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Ghost;
import com.cskaoyan.pacman.model.PacMan;
import com.cskaoyan.pacman.status.GameStatus;

/**
 * 基于父节点的GameStatus生成子节点的GameStatus
 * GameStatus承担的功能是信息的载体
 * {
 *     foods：食物的坐标信息
 *     pacman: pacman的坐标信息
 *     ghost: ghost的坐标信息
 * }
 */
public class GameStatusUtil {

    /**
     * 如果Pacman移动，生成的GameStatus的Pacman坐标要更新
     * 如果Ghost移动，生成的GameStatus的Ghost坐标要更新
     * 需要一个参数能够区分是Pacman移动还是幽灵移动：这个参数可以是int，也可以boolean,也可以是String，也可以是枚举
     */
    public static GameStatus nextGameStatus(GameStatus gameStatus, Move move, Coordinate coordinate){
        GameStatus nextGameStatus = new GameStatus();
        // 可以直接等于，使用的使用一个值，因为墙不会变
        nextGameStatus.walls = gameStatus.walls;
        // 这个可以不？？ 不行，因为子节点中食物有可能会被吃掉，不能共享值
        // nextGameStatus.foods = gameStatus.foods;

        nextGameStatus.foods = new boolean[gameStatus.foods.length][gameStatus.foods[0].length];
        for (int x = 0; x < gameStatus.foods.length; x++) {
            for (int y = 0; y < gameStatus.foods[x].length; y++) {
                nextGameStatus.foods[x][y] = gameStatus.foods[x][y];
            }
        }
        //Pacman坐标更新
        //Ghost坐标更新
        // 有没有缺少点什么？ 食物 -> pacman移动有可能导致食物被吃掉
        if (move == Move.PACMAN) {
            // Pacman移动
            nextGameStatus.pacMan = new PacMan(coordinate); // 需要Pacman的坐标
            nextGameStatus.ghost = new Ghost(gameStatus.ghost.coordinate);
            // 食物被吃掉
            nextGameStatus.foods[coordinate.x][coordinate.y] = false;
        }else {
            // 幽灵移动
            nextGameStatus.pacMan = new PacMan(gameStatus.pacMan.coordinate);
            nextGameStatus.ghost = new Ghost(coordinate); // 需要Ghost的坐标
        }

        return nextGameStatus;
    }
}
