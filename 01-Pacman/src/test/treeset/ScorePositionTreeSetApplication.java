package test.treeset;

import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.ScorePosition;
import com.cskaoyan.pacman.util.TreeSetUtil;

import java.util.TreeSet;

public class ScorePositionTreeSetApplication {
    public static void main(String[] args) {
        TreeSet<ScorePosition> treeSet = TreeSetUtil.initScorePositionTreeSet();

        // 定义5个对象，放入到treeSet中
        ScorePosition scorePosition1 = new ScorePosition(1, Position.LEFT);
        ScorePosition scorePosition2 = new ScorePosition(2, Position.RIGHT);
        ScorePosition scorePosition3 = new ScorePosition(3, Position.UP);
        ScorePosition scorePosition4 = new ScorePosition(4, Position.DOWN);
        ScorePosition scorePosition5 = new ScorePosition(5, Position.STOP);
        treeSet.add(scorePosition1);
        treeSet.add(scorePosition2);
        treeSet.add(scorePosition3);
        treeSet.add(scorePosition4);
        treeSet.add(scorePosition5);

        // 想要拿到得分最高的 对应的方位
        Position position1 = treeSet.pollLast().position;
        // 想要拿到得分最低的 对应的方位
        Position position2 = treeSet.pollFirst().position;
        System.out.println(position1);
        System.out.println(position2);
    }
}
