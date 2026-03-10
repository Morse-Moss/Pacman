package com.cskaoyan.pacman.util;

import com.cskaoyan.pacman.model.DangerNode;
import com.cskaoyan.pacman.model.Node;
import com.cskaoyan.pacman.model.ScorePosition;

import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetUtil {

    public static TreeSet<Node> initNodeTreeSet(){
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
        return treeSet;
    }
    public static TreeSet<DangerNode> initDangerNodeTreeSet() {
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
        return treeSet;
    }

    public static TreeSet<ScorePosition> initScorePositionTreeSet() {
        // 定义一个从小到大排序的TreeSet
        TreeSet<ScorePosition> treeSet = new TreeSet<>(new Comparator<ScorePosition>() {
            @Override
            public int compare(ScorePosition sp1, ScorePosition sp2) {
                double diff = sp1.score - sp2.score;
                return diff > 0? 1 : -1;
            }
        });
        return treeSet;
    }

}
