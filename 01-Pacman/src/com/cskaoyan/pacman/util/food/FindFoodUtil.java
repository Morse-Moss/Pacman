package com.cskaoyan.pacman.util.food;

import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.search.BfsUtil;

public class FindFoodUtil {

    public static Coordinate getFoodCoordinateByBFS(GameStatus gameStatus) {
        // 之前把广度优先遍历的代码提取了，提取到工具类里
        Node foodNode = BfsUtil.getNode(gameStatus,false);
        return foodNode.coordinate;
    }
}
