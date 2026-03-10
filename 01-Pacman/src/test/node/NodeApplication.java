package test.node;

import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;

import java.nio.charset.CoderResult;
import java.util.LinkedList;

/**
 * %%%%%%%%%%
 * %G      .%
 * %     P  %
 * %   %%%% %
 * %   %    %
 * %   % %%%%
 * %.  %   .%
 * %%%%%%%%%%
 *
 *
 * Pacman的坐标(6,5)
 * Pacman右上角的食物的坐标(8,6)
 */
public class NodeApplication {
    public static void main(String[] args) {
        Coordinate foodCoordinate = new Coordinate(8, 6);
        // 如果给Pacman一个Node对象，能否让Pacman找到食物
        // 让Pacman往上走一步，往右走两步；或者往右走两步，往上走一步
        // 构造Pacman当前位置的节点 -> 行进路径上的每一个位置的节点
        Node start = new Node(new Coordinate(6, 5));
        Node step1 = new Node(new Coordinate(6, 6), start, Position.UP); // 往上走一步
        Node step2 = new Node(new Coordinate(7, 6), step1, Position.RIGHT);// 往右走一步
        Node end = new Node(new Coordinate(8, 6), step2, Position.RIGHT); // 往下走一步

        if (end.coordinate.equals(foodCoordinate)) {
            // 找到行进计划
            // 如果给你到一个end对象，你知道从Pacman位置到食物位置应该怎么走不？
            // 找到最前面的一个节点，一直到没有preNode节点为止就是第一个节点

            // 能否根据Node获取一个行进计划呢

            // 从end开始找，不断往前找，直到找到preNode为null的节点
            // 增加一个栈这样的容器，用来存储我们的行进位置
            LinkedList<Position> stack = new LinkedList<>();

            Node temp = end; // 临时变量，用来做判断的，记录当前节点，遍历的时候，不断去判断是否有前置节点
            while (temp.preNode != null) {
                //System.out.println(temp.position);
                // temp.position顺序反了，这里输出的 →→↑
                // 期望最终获取的是↑→→，怎么才能获得一个↑→→
                // 利用栈 先进后出，后进先出
                stack.push(temp.position);
                temp = temp.preNode;
            }

            for (Position position : stack) { // ↑→→
                System.out.println(position);
            }
        }



    }
}
