package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.model.ScorePosition;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.TreeSetUtil;
import com.cskaoyan.pacman.util.gamestatus.GameStatusUtil;
import com.cskaoyan.pacman.util.gamestatus.Move;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.TreeSet;

/**
 * 极小化极大算法
 * 代码的分析：
 * 二、
 * Max要做的事
 * 1. 基于Pacman的坐标(节点)找到所有的孩子节点(不撞墙)，孩子节点中包含了方位的信息和坐标信息
 * 2. 计算每一个子节点的得分
 *      a. 子节点的得分是从min层的，要调用min层的方法
 * 3. 从所有的子节点中拿到得分最高的方位
 *      a. 要做排序，取最大值
 *      b. 封装的信息中还要有位置信息
 *
 * 小结论：封装一个类，其中包含了得分信息和位置信息，能够基于得分取排序
 * 如果是从小到大排序 treeSet.pollLast()
 *
 * Min要做的事
 * 1. 基于Ghost的坐标(节点)找到所有的孩子节点(不撞墙)，孩子节点中包含了方位的信息和坐标信息
 * 2. 计算每一个子节点的得分
 *      a. 子节点的得分是从max层的，要调用max层的方法
 * 3. 从所有的子节点中拿到得分最小的方位
 *      a. 要做排序，取最小值
 *      b. 封装的信息中还要有位置信息
 * treeSet.pollFirst()
 *
 * 互相调用要设置退出条件
 *
 *
 * 优化：
 *   Java程序的执行效率
 *   算法上的优化 alpha-beta剪枝算法
 */
public class PacmanMiniMax implements Agent {
    // 得分：分为两部分
    //    1. 当前走的这一步造成的得分
    //    2. 上一步的得分
    //    做一个相加 得到总分
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {

        Queue<Position> queue = new LinkedList<>();
        // 需要设置退出条件 -> 递归的出口
        // 设置一个遍历深度
        int depth = 3;
        ScorePosition scorePosition = max(depth,gameStatus);
        queue.add(scorePosition.position);// 把最优的位置放进去
        return queue;
    }

    // 分析得分，需要提供信息，GameStatus作为信息的载体，需要作为参数传入
    public ScorePosition max(int depth, GameStatus gameStatus) {
        if (depth == 0) {
            // 到达递归的出口
            return new ScorePosition(0,Position.STOP);
        }
        depth--;
        // 找到Pacman的所有子节点
        // 使用Pacman坐标作为当前节点坐标来找子节点
        Node current = new Node(gameStatus.pacMan.coordinate);
        List<Node> pacmanChildNodes = Calculation.findChildNodes(current, gameStatus.walls);
        // 遍历所有子节点，找到得分最高的子节点
        TreeSet<ScorePosition> treeSet = TreeSetUtil.initScorePositionTreeSet();
        for (Node pacmanChildNode : pacmanChildNodes) {
            // 找到子节点之后，需要把当前节点的状态设置为子节点的状态
            int stepScore = 0;
            // pacman是否有吃到食物，pacman是否有撞到幽灵
            if (gameStatus.foods[pacmanChildNode.coordinate.x][pacmanChildNode.coordinate.y]) {
                stepScore += 50;
            }
            if (gameStatus.ghost.coordinate.equals(pacmanChildNode.coordinate)) {
                stepScore -= 1000;
            }
            // 构造下一步的游戏状态信息
            GameStatus nextGameStatus = GameStatusUtil.nextGameStatus(gameStatus, Move.PACMAN, pacmanChildNode.coordinate);
            // 获得子节点的得分
            ScorePosition minResult = min(depth,nextGameStatus);
            if (minResult == null) {
                continue;
            }
            int previousScore = minResult.score;

            int score = stepScore + previousScore;
            ScorePosition scorePosition = new ScorePosition(score, pacmanChildNode.position);
            treeSet.add(scorePosition);
        }
        ScorePosition scorePosition = treeSet.pollLast();
        if (scorePosition == null) {
            return new ScorePosition(0, Position.STOP);
        }
        return scorePosition;
    }

    // min方法是否需要depth?
    // 需要,min方法要调用max方法，而max方法需要呀
    public ScorePosition min(int depth, GameStatus gameStatus) {
        // 找到幽灵的所有子节点
        Node current = new Node(gameStatus.ghost.coordinate);
        List<Node> ghostChildNodes = Calculation.findChildNodes(current, gameStatus.walls);

        if (ghostChildNodes.isEmpty()) {
            return new ScorePosition(0, Position.STOP);
        }

        // 遍历所有子节点，找到得分最低的子节点
        TreeSet<ScorePosition> treeSet = TreeSetUtil.initScorePositionTreeSet();
        for (Node ghostChildNode : ghostChildNodes) {
            int stepScore = 0;
            // 幽灵是否有撞到pacman
            if (gameStatus.pacMan.coordinate.equals(ghostChildNode.coordinate)) {
                stepScore -= 1000;
            }

            GameStatus nextGameStatus = GameStatusUtil.nextGameStatus(gameStatus, Move.GHOST, ghostChildNode.coordinate);
            ScorePosition maxResult = max(depth,nextGameStatus);
            if (maxResult == null) {
                continue;
            }
            int previousScore = maxResult.score;

            int score = stepScore + previousScore;
            ScorePosition scorePosition = new ScorePosition(score, ghostChildNode.position);
            treeSet.add(scorePosition);
        }
        ScorePosition scorePosition = treeSet.pollFirst();
        if (scorePosition == null) {
            return new ScorePosition(0, Position.STOP);
        }
        return scorePosition;
    }
}
