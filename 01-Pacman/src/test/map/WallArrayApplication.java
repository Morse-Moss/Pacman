package test.map;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class WallArrayApplication {

    public static void main(String[] args) {
        // true true true true true
        // true false false false true
        // true false false false true
        // true false false false true
        // true true true true true
        boolean[][] walls = new boolean[5][5];
        // 初始化第一行直到最后一行
        walls[0] = new boolean[]{true,true,true,true,true};
        walls[1] = new boolean[]{true,false,false,false,true};
        walls[2] = new boolean[]{true,false,false,false,true};
        walls[3] = new boolean[]{true,false,false,false,true};
        walls[4] = new boolean[]{true,true,true,true,true};

        // pacman当前的位置
        Position position = new Position();
        position.x = 2;
        position.y = 3;

        // 这个pacman可以往哪个坐标点走？
        Position left = new Position(2,2);
        Position right = new Position(2,4);
        Position up = new Position(1,3);
        Position down = new Position(3,3);

        List<Position> availablePositions = new ArrayList<>();
        // 先构造数组，然后将数组转换成list
        List<Position> allPositions = Arrays.asList(new Position[]{left, right, up, down});
        for (Position allPosition : allPositions) {
            if (!walls[allPosition.x][allPosition.y]){
                availablePositions.add(allPosition);
            }
        }


        for (Position availablePosition : availablePositions) {
            System.out.println(availablePosition);
        }
        // 能跟上不 -> 后续判断哪些位置是可以行动的


    }
}
class Position{
    public int x;
    public int y;

    public Position() {
    }

    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Position{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
