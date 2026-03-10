package test.treeset;

import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Node;

import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetApplication {
    public static void main(String[] args) {
        TreeSet<Node> treeSet = new TreeSet<>(new Comparator<Node>() {
            // 根据node的totalCost进行排序的treeSet
            // totalCost值小的排在前面
            // 如果totalCost相同,preCost值大的放在前面
            @Override
            public int compare(Node n1, Node n2) {
                double diff = n1.totalCost - n2.totalCost;
                if (diff == 0) {
                    diff = n2.preCost - n1.preCost;
                }
                return diff > 0 ? 1 : -1;
            }
        });

        Node node1 = new Node(new Coordinate(1, 2), null, null, 1, 2);
        Node node2 = new Node(new Coordinate(2, 2), null, null, 1, 5);
        Node node3 = new Node(new Coordinate(1, 3), null, null, 1, 1);
        Node node4 = new Node(new Coordinate(3, 5), null, null, 1, 3);
        Node node5 = new Node(new Coordinate(4, 2), null, null, 1, 6);
        Node node6 = new Node(new Coordinate(5, 2), null, null, 2, 1);
        Node node7 = new Node(new Coordinate(4, 6), null, null, 1, 2);

        treeSet.add(node1);
        treeSet.add(node2);
        treeSet.add(node3);
        treeSet.add(node4);
        treeSet.add(node5);
        treeSet.add(node6);
        treeSet.add(node7);

        Node node = treeSet.pollFirst();
        System.out.println("node = " + node);
    }
}
