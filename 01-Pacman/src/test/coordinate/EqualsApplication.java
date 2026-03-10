package test.coordinate;

import com.cskaoyan.pacman.model.Coordinate;

public class EqualsApplication {
    public static void main(String[] args) {
        Coordinate coordinate1 = new Coordinate(5, 3);
        Coordinate coordinate2 = new Coordinate(5, 3);

        // 如果没有重写equals方法，那么默认比较的是地址值
        // 重写equals方法之后，通过比较对象的内容确定里面的信息是否一致
        // coordinate1.x == coordinate2.x && coordinate1.y == coordinate2.y认为是同一个坐标可以不？
        // 重写equals方法
        System.out.println(coordinate1.equals(coordinate2));

        // 后续比较坐标，就可以通过Coordinate的equals方法做比较了
    }
}
