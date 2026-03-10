package test.treeset;

import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.DangerNode;

import java.util.Comparator;
import java.util.TreeSet;

public class DangerNodeTreeSetApplication {

    public static void main(String[] args) {
        TreeSet<DangerNode> treeSet = new TreeSet<>(new Comparator<DangerNode>() {
            // 按照ghostDistance从大到小
            // 如果ghostDistance相同，按照foodDistance从小到大排列
            @Override
            public int compare(DangerNode n1, DangerNode n2) {
                double diff = n2.ghostDistance - n1.ghostDistance;
                if (diff == 0) {
                    diff = n1.foodDistance - n2.foodDistance;
                }
                return diff > 0 ? 1 : -1;
            }
        });

        DangerNode node1 = new DangerNode(Position.RIGHT, 3, 3);
        DangerNode node2 = new DangerNode(Position.UP, 4, 1);
        DangerNode node3 = new DangerNode(Position.LEFT, 3, 3);
        DangerNode node4 = new DangerNode(Position.DOWN, 5, 2);
        DangerNode node5 = new DangerNode(Position.STOP, 3, 4);
        DangerNode node6 = new DangerNode(Position.RIGHT, 5, 3);


        treeSet.add(node1);
        treeSet.add(node2);
        treeSet.add(node3);
        treeSet.add(node4);
        treeSet.add(node5);
        treeSet.add(node6);

        DangerNode node = treeSet.pollFirst();
        System.out.println(node);


    }
}
