package com.cskaoyan.pacman.agent.pacman;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.search.BfsUtil;

import java.util.*;

/**
 * getPlan中寻找node的方法，封装到BfsUtil中
 * 1. 选中想要封装的代码
 * 2. ctrl+alt+m做方法提取
 * 3. 提取的方法放到你需要的位置(比如工具类)
 */
public class PacmanBFS2 implements Agent {
    @Override
    public Queue<Position> getPlan(GameStatus gameStatus) {
        //Queue<Position> routerPlan = BfsUtil.getPositions(gameStatus);
        //if (routerPlan != null) return routerPlan;
        return BfsUtil.getPositions(gameStatus);
        /*Node node = BfsUtil.getNode(gameStatus);
        if (node != null) {
            return Calculation.getQueueByEndNode(node);
        }
        return null;*/
    }




}
