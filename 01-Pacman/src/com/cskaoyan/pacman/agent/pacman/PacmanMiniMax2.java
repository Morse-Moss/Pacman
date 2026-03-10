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
import com.cskaoyan.pacman.util.gamestatus.GameStatusUtil;
import com.cskaoyan.pacman.util.gamestatus.MinimaxGameStatusUtil;
import com.cskaoyan.pacman.util.gamestatus.Move;
import com.cskaoyan.pacman.util.search.AStarUtil;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.TreeSet;

/**
 * 极小化极大算法
 * 优化：
 *   Java程序的执行效率
 *   算法上的优化 算法
 *
 * Java程序层面的优化
 *  创建了很多的GameStatus对象 -> 信息是冗余的
 *  创建对象是一项很消耗性能和时间的操作
 * GameStatus创建对象来做优化 -> 只封装满足minmax算法所需要的信息
 *
 * 问题：
 * 1. 接下来几步都没有吃到食物，并且没有幽灵的威胁，导致转圈的问题 -> 判断scorePosition.score == 0 让它按照A*算法规划一步路径
 * 2. pacman和幽灵杠上了，而pacman如果往别的方向走一定会死亡的问题 -> 最高的得分也是 < 0,判断条件变为scorePosition.score <= 0
 * 3. 在幽灵过来之前Pacman离食物很近了，但是呢他不吃，它在晃悠 -> 你先吃掉的情况下得分更高，先走的情况下depth的值更高
 *    如果吃到食物，额外增加depth值作为分数
 *
 * 针对于MiniMax算法的优化 -> 优化
 *  剪枝
 *    1. 幽灵回合，吃掉pacman，游戏结束了 发生在min层这里for循环可以中断
 *    2. 如果pacman把所有的食物都吃掉了，游戏结束了 max层这里for循环可以中断
 */
public class PacmanMiniMax2 implements Agent {

    // 所有的遍历过程中，使用的墙是相同的墙
    public boolean[][] walls;

    /**
     * Pacman有可能进入一个必死的状态
     * 如果得分是<0的，是不是最好的结果就是要死了
     *
     */
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        //int depth = 8;
        int depth = GameParameter.depth;


        // 给头结点根据GameStatus构造一个MinimaxGameStatus对象(信息满足接下来的minmax算法)
        MinimaxGameStatus minimaxGameStatus = MinimaxGameStatusUtil.getMinimaxGameStatus(gameStatus);
        // 遍历之前给walls做一个赋值
        walls = gameStatus.walls;

        // 从头节点开始遍历
        // 设定了步数，这6步没有得分,scorePosition中的score的值为0
        // 有可能导致的问题就是绕圈
        ScorePosition scorePosition = max(depth, minimaxGameStatus);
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

    public ScorePosition max(int depth, MinimaxGameStatus minimaxGameStatus){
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
            ScorePosition nextScorePosition = min(depth,nextMinimaxGameStatus);

            // 如果 min 返回 null，跳过这个节点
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
        }
        ScorePosition scorePosition = treeSet.pollLast();
        // 如果 treeSet 为空，返回默认值
        if (scorePosition == null) {
            return new ScorePosition(0, Position.STOP);
        }
        return scorePosition;
    }
    public ScorePosition min(int depth, MinimaxGameStatus minimaxGameStatus){
        // 1. 找到所有的孩子节点 -> 根据幽灵坐标来找所有的孩子节点
        List<Node> ghostChildNodes = Calculation.findChildNodes(minimaxGameStatus.ghostCoordinate, walls);

        // 如果没有 Ghost（ghostChildNodes 为空），返回默认得分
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
            ScorePosition nextScorePosition = max(depth,nextMinimaxGameStatus);

            // 如果 max 返回 null，跳过这个节点
            if (nextScorePosition == null) {
                continue;
            }

            // 得分
            int score = stepScore + nextScorePosition.score;
            ScorePosition scorePosition = new ScorePosition(score,ghostChildNode.position);
            treeSet.add(scorePosition);
        }
        ScorePosition scorePosition = treeSet.pollFirst();
        // 如果 treeSet 为空，返回默认值
        if (scorePosition == null) {
            return new ScorePosition(0, Position.STOP);
        }
        return scorePosition;
    }

}
