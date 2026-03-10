package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.PositionUtil;

import java.util.*;

/**
 * 随机移动而不撞墙
 * 探索：Pacman移动路径问题
 * 把重复的代码封装一下
 *
 * 核心思路：遍历position而不是coordinate,coordinate是根据position计算出来的
 */
public class PacmanRandomMoveAvoidWallPro implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        LinkedList<Position> queue = new LinkedList<>();
        // pacman的坐标 -> 拿到它的上下左右四个方位的坐标 -> 判断是否有墙
        Coordinate coordinate = gameStatus.pacMan.coordinate;

        // 假如我们拿到了上下左右四个点的坐标，我们就可以判断是否有枪
        //List<Position> positions = Arrays.asList(Position.UP, Position.DOWN, Position.LEFT, Position.RIGHT);
        List<Position> positions = PositionUtil.allPositions();
        // 获得对应的坐标 -> 判断是否是墙，如果不是墙，这个Position到availablePosition中
        ArrayList<Position> availablePosition = new ArrayList<>();
        for (Position position : positions) {
            // 获得当前方位的坐标
            // 根据Pacman的坐标和位置来计算，比如pacman的位置是(5,5),提供一个Position.RIGHT -> (6,5)
            // 这个方法是新写的
            Coordinate nextCoordinate = coordinate.nextCoordinate(position);
            // 下面这个方法是提供好的，可以直接用的
            //Coordinate nextCoordinate = Calculation.getCoordinate(coordinate, position);
            // 判断这个节点是否是墙
            if (gameStatus.walls[nextCoordinate.x][nextCoordinate.y] == false) {
                // 如果不是墙，就增加到可以移动的方向中
                availablePosition.add(position);
            }
        }




        // 从availablePosition中随机找一个方向
        int random = (int) (Math.random() * availablePosition.size());
        queue.offer(availablePosition.get(random));


        return queue;
    }
}
