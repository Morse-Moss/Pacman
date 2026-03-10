package com.cskaoyan.pacman.model;

import com.cskaoyan.pacman.agent.Agent;
import com.cskaoyan.pacman.config.GameParameter;
import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.util.Calculation;
import com.cskaoyan.pacman.util.ClassUtils;

import java.util.*;

/**
 * @ClassName PacMan
 * @Version V1.0
 **/
public class PacMan {

    //搜寻遍历的路径 -> Pacman搜索过的点的坐标，后面看深度优先遍历，广度优先遍历，A*算法，搜索范围的 => 黄色
    public LinkedHashSet<Coordinate> pacmanTraversedNodes = new LinkedHashSet<>();

    // pacman的当前的坐标 => 用来判断食物和下一节点坐标的
    public Coordinate coordinate;

    //从pacman到目标位置的方向集合,也就是pacman的行进路线
    public Queue<Position> routerPlan; // => 从pacmanAgent中的getPlan方法来获取的 ，比如获得一个 queue
    // queue.offer(Position.UP) queue.offer(Position.RIGHT) queue.offer(Position.RIGHT)

    public Node routerPaint; // 用来绘制行进计划的节点对象


    private Agent agent; // 行进计划通过哪一个Agent对象来获取的，agent对象取决于config.properties配置文件中的pacmanAgent对应的值

    public PacMan(Coordinate coordinate) {
        this.coordinate = coordinate;

        Class<? extends Agent> aClass = Agent.class;

        try {
            //查询的到当前项目中的所有Class对象
            List<Class> classList = ClassUtils.getAllClasses();
            String ghostAgent = GameParameter.pacmanAgent;
            for (Class clazz : classList) {
                //如果遍历出来的类是Agent的子类对象，并且类的名称中包含配置的名称，则是我们需要的
                if(aClass.isAssignableFrom(clazz)){
                    if(clazz.getSimpleName().toLowerCase().contains(ghostAgent.toLowerCase())){
                        this.agent = (Agent) clazz.newInstance();
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e) {
            throw new RuntimeException(e);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public void setPlan(GameStatus gameStatus) {
        if(routerPlan == null || routerPlan.isEmpty()){
            // Clear traversed nodes before planning new route
            pacmanTraversedNodes.clear();
            // agent 这个词我们前面见过没？ -> 通过config.properties配置的agent类，来获得对应的agent对象
            // agent对象初始化过程用到了反射技术
            // this.agent = (Agent) clazz.newInstance();
            routerPlan = agent.getPlan(gameStatus);
        }
        Position[] positions = routerPlan.toArray(new Position[]{});
        //起始节点
        routerPaint = new Node(coordinate);
        for (int i = 0; i < positions.length; i++) {
            Coordinate coord = Calculation.getCoordinate(routerPaint.coordinate, positions[i]);
            routerPaint = new Node(coord, routerPaint, positions[i]);
        }
    }

    public void move() {
        if(routerPlan != null && !routerPlan.isEmpty()){
            Position poll = routerPlan.poll();
            coordinate = Calculation.getCoordinate(coordinate, poll);
        }
    }
}
