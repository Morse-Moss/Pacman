package com.cskaoyan.pacman.agent.ghost;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.distance.ManhattanDistance;
import com.cskaoyan.pacman.util.search.AStarUtil;

import java.util.Queue;

public class GhostChasePacman2 implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        // fromCoordinate:幽灵的坐标
        // toCoordinate:Pacman的坐标
        Coordinate ghostCoordinate = gameStatus.ghost.coordinate;
        Coordinate pacmanCoordinate = gameStatus.pacMan.coordinate;
        Node node = AStarUtil.find(ghostCoordinate, pacmanCoordinate, gameStatus, new ManhattanDistance());
        if (node!= null) {
            /*Queue<Position> queue = Calculation.getQueueByEndNode(node);
            Position firstStepPosition = queue.poll();
            queue.clear();
            queue.offer(firstStepPosition);
            return queue;*/
            return Calculation.getFirstStepPositionByNode(node);
        }
        return null;
    }
}
