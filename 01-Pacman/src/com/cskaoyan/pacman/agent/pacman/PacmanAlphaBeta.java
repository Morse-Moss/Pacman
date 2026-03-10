package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.config.GameParameter;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.model.ScorePosition;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.status.MinimaxGameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.TreeSetUtil;
import com.cskaoyan.pacman.util.distance.ManhattanDistance;
import com.cskaoyan.pacman.util.food.FindFoodUtil;
import com.cskaoyan.pacman.util.gamestatus.MinimaxGameStatusUtil;
import com.cskaoyan.pacman.util.gamestatus.Move;
import com.cskaoyan.pacman.util.search.AStarUtil;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.TreeSet;

/**
 * MiniMax算法的基础上做alpha-beta剪枝
 * 1. max方法里更新alpha,取当前节点值和alpha值之间的较大值
 *       alpha=Math.max(alpha,scorePosition.score);
 *       if(alpha>=beta){
 *           break;
 *       }
 * 2. min方法里更新beta,取当前节点值和beta值之间的较小值
 *       beta=Math.min(beta,scorePosition.score);
 *       if(alpha>=beta){
 *           break;
 *       }
 * 3. 剪枝的条件是alpha>=beta
 *
 * 体现在代码里，就是给方法传入alpha和beta，基于上面的值做判断即可
 }
 */
public class PacmanAlphaBeta implements Agent {

    // 所有的遍历过程中，使用的墙是相同的墙
    public boolean[][] walls;

    /**
     * Pacman有可能进入一个必死的状态
     * 如果得分是<0的，是不是最好的结果就是要死了
     *
     */
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        int depth = GameParameter.depth;


        // 给头结点根据GameStatus构造一个MinimaxGameStatus对象(信息满足接下来的minmax算法)
        MinimaxGameStatus minimaxGameStatus = MinimaxGameStatusUtil.getMinimaxGameStatus(gameStatus);
        // 遍历之前给walls做一个赋值
        walls = gameStatus.walls;

        int alpha = Integer.MIN_VALUE; // 其他任意的int类型的值都比他大 -> 更新两个值之间的较大值
        int beta = Integer.MAX_VALUE; // 其他任意的int类型的值都比他小 -> 更新两个值之间的较小值

        // 从头节点开始遍历
        // 设定了步数，这6步没有得分,scorePosition中的score的值为0
        // 有可能导致的问题就是绕圈
        ScorePosition scorePosition = max(depth, minimaxGameStatus,alpha,beta);
        if (scorePosition.score <= 0){
            // 未来的几步都没有得分的情况，我们不先不用MiniMax去找下一个方向
            // 可以考虑使用A*算法，让Pacman先去吃食物
            Coordinate foodCoordinate = FindFoodUtil.getFoodCoordinateByBFS(gameStatus);
            Node node = AStarUtil.find(minimaxGameStatus.pacmanCoordinate, foodCoordinate, gameStatus, new ManhattanDistance());
            Queue<Position> queue = Calculation.getFirstStepPositionByNode(node);
            return queue;
        }else {
            Position selectedPosition = scorePosition.position; // 最优结果
            LinkedList<Position> queue = new LinkedList<>();
            queue.add(selectedPosition);
            return queue;
        }

    }

    public ScorePosition max(int depth, MinimaxGameStatus minimaxGameStatus,int alpha,int beta){
        // 1. 设置了一个退出条件
        if (depth == 0){
            return new ScorePosition();// score是基本类型的int，默认值就是0
        }
        depth--;
        // 2. 找到所有的孩子节点 -> 根据坐标来找所有的孩子节点
        //                       max层，根据pacman的坐标来找孩子节点
        List<Node> pacmanChildNodes = Calculation.findChildNodes(minimaxGameStatus.pacmanCoordinate, walls);

        // 3. 遍历所有的孩子节点 -> 每一个孩子节点都计算得分 -> 找到最大的得分
        //   a. 构造一个TreeSet,能够有序的存储分数和位置
        TreeSet<ScorePosition> treeSet = TreeSetUtil.initScorePositionTreeSet();
        for (Node pacmanChildNode : pacmanChildNodes) {
            // b. stepScore: 这一步产生的得分 (1)pacman吃到食物 (2)pacman撞到幽灵
            int stepScore = 0;
            if (minimaxGameStatus.foods[pacmanChildNode.coordinate.x][pacmanChildNode.coordinate.y]){
                stepScore += 50 + depth;


            }
            if (pacmanChildNode.coordinate.equals(minimaxGameStatus.ghostCoordinate)){
                stepScore -= 1000;
                // 如果pacman和幽灵重合了
                ScorePosition scorePosition = new ScorePosition(stepScore,pacmanChildNode.position);
                treeSet.add(scorePosition);
                continue;
            }
            // c. 下一个状态 -> 下一个状态的得分
            // 根据当前孩子节点的pacman的坐标构造一个新的MinimaxGameStatus

            MinimaxGameStatus nextMinimaxGameStatus = MinimaxGameStatusUtil.next(minimaxGameStatus, pacmanChildNode.coordinate, Move.PACMAN);
            ScorePosition nextScorePosition = min(depth,nextMinimaxGameStatus,alpha,beta);

            // Null check added
            if (nextScorePosition == null) {
                continue;
            }

            // 得分
            int score = stepScore + nextScorePosition.score;
            if (MinimaxGameStatusUtil.findAvailableFoodCount(nextMinimaxGameStatus) == 0){
                score += 10000;
                // 如果所有食物都吃完了，不继续遍历了
                return new ScorePosition(score,pacmanChildNode.position);
            }
            ScorePosition scorePosition = new ScorePosition(score,pacmanChildNode.position);
            treeSet.add(scorePosition);
            // >>>>>>> 更新alpha
            if(scorePosition.score>=beta){
                break;
            }
            alpha=Math.max(alpha,scorePosition.score);
        }
        ScorePosition scorePosition = treeSet.pollLast();
        if (scorePosition == null) {
            return new ScorePosition(0, Position.STOP);
        }
        return scorePosition;
    }
    public ScorePosition min(int depth, MinimaxGameStatus minimaxGameStatus,int alpha,int beta){
        // 1. 找到所有的孩子节点 -> 根据幽灵坐标来找所有的孩子节点
        List<Node> ghostChildNodes = Calculation.findChildNodes(minimaxGameStatus.ghostCoordinate, walls);

        // If no Ghost, return default
        if (ghostChildNodes.isEmpty()) {
            return new ScorePosition(0, Position.STOP);
        }

        // 2. 遍历所有的孩子节点 -> 每一个孩子节点都计算得分 -> 找到最小的得分
        //   a. 构造一个TreeSet,能够有序的存储分数和位置
        TreeSet<ScorePosition> treeSet = TreeSetUtil.initScorePositionTreeSet();

        for (Node ghostChildNode : ghostChildNodes) {
            // b . 这一步产生的得分 (1) 幽灵吃到pacman
            int stepScore = 0;
            if (ghostChildNode.coordinate.equals(minimaxGameStatus.pacmanCoordinate)){
                stepScore -= 1000;
                return new ScorePosition(stepScore,ghostChildNode.position);
            }

            // c. 下一个状态 -> 下一个状态的得分
            MinimaxGameStatus nextMinimaxGameStatus = MinimaxGameStatusUtil.next(minimaxGameStatus, ghostChildNode.coordinate, Move.GHOST);
            ScorePosition nextScorePosition = max(depth,nextMinimaxGameStatus,alpha,beta);

            // Null check added
            if (nextScorePosition == null) {
                continue;
            }

            // 得分
            int score = stepScore + nextScorePosition.score;
            ScorePosition scorePosition = new ScorePosition(score,ghostChildNode.position);
            treeSet.add(scorePosition);
            // >>>>>>> 更新beta
            if(alpha>=scorePosition.score){
                break;
            }
            beta=Math.min(beta,scorePosition.score);
        }
        ScorePosition scorePosition = treeSet.pollFirst();
        if (scorePosition == null) {
            return new ScorePosition(0, Position.STOP);
        }
        return scorePosition;
    }

}
