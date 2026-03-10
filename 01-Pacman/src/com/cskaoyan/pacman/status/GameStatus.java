package com.cskaoyan.pacman.status;

import com.cskaoyan.pacman.draw.Position;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Ghost;
import com.cskaoyan.pacman.model.PacMan;
import com.cskaoyan.pacman.util.Constant;
import com.cskaoyan.pacman.util.MapLoader;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * @ClassName GameStatus
 * @Description: TODO 游戏内此时的状态
 * @Version V1.0
 **/
public class GameStatus {

    public int xNum;

    // y轴高度 左下角为坐标原点
    public int yNum;

    // 地图的文本信息
    public Character[][] gameMap;

    // 下面的信息都是通过解析gameMap得到的 -> 下面这些信息用来做游戏状态的判断(还有路径规划)

    //墙的位置
    public boolean[][] walls;

    //食物位置 -> 食物的信息，如果pacman当前位置是食物，那么就吃掉这个食物 ，假如当前坐标为 x,y
    //           怎么才算吃掉食物呢？ foods[x][y] = false
    //           同时availableFoods --
    //           如果availableFoods == 0 游戏结束
    public boolean[][] foods;

    //食物总数
    public int totalFoods;

    //剩余的食物数量
    public int availableFoods;


    //幽灵列表
    public List<Ghost> ghostList;

    public Ghost ghost;

    //pacman信息
    public PacMan pacMan;

    public LinkedList<Position> keyBoardQueue = new LinkedList<>();
    // wsad来移动呢
    public LinkedList<Position> ghostKeyBoardQueue = new LinkedList<>();


    //在游戏状态对象中去进一步初始化地图、pacman、幽灵、食物等
    public GameStatus(String gameMap) {
        this.ghostList = new ArrayList<>();
        //读取加载地图信息
        List<String> mapData = MapLoader.load(gameMap);

        //初始化地图
        initMap(mapData);

    }

    public GameStatus() {

    }

    // 读取地图的具体信息，初始化GameStatus对象
    private void initMap(List<String> mapData) {
        yNum = mapData.size();
        xNum = mapData.get(0).length();

        gameMap = new Character[xNum][yNum];
        walls = new boolean[xNum][yNum];
        foods = new boolean[xNum][yNum];

        //遍历地图的每一行 y轴
        for (int i = 0; i < yNum; i++) {
            String line = mapData.get(i);
            //遍历每一行的每个字符信息 x轴
            for (int j = 0; j < line.length(); j++) {
                //遍历每一行中的每个字符，也就是渲染每一行的墙、食物、幽灵、pacman信息
                char c = line.charAt(j);
                //坐标原点转换
                gameMap[j][yNum - 1 - i] = c;

                if(c == Constant.WALL){
                    walls[j][yNum - 1 - i] = true;
                }else if(c == Constant.FOODS){
                    foods[j][yNum - 1 - i] = true;
                    totalFoods ++;
                }else if(c == Constant.PACMAN){
                    pacMan = new PacMan(new Coordinate(j, yNum - 1 - i));
                }else if(c == Constant.GHOST){
                    ghostList.add(new Ghost(new Coordinate(j, yNum - 1 - i)));
                }
            }
        }
        availableFoods = totalFoods;
        if(ghostList.size() > 0){
            ghost = ghostList.get(0);
        }
        //ghost = ghostList.get(0);
    }

    public int getxNum() {
        return xNum;
    }

    public void setxNum(int xNum) {
        this.xNum = xNum;
    }

    public int getyNum() {
        return yNum;
    }

    public void setyNum(int yNum) {
        this.yNum = yNum;
    }

    public Character[][] getGameMap() {
        return gameMap;
    }

    public void setGameMap(Character[][] gameMap) {
        this.gameMap = gameMap;
    }

    public boolean[][] getWalls() {
        return walls;
    }

    public void setWalls(boolean[][] walls) {
        this.walls = walls;
    }

    public boolean[][] getFoods() {
        return foods;
    }

    public void setFoods(boolean[][] foods) {
        this.foods = foods;
    }

    public int getTotalFoods() {
        return totalFoods;
    }

    public void setTotalFoods(int totalFoods) {
        this.totalFoods = totalFoods;
    }

    public int getAvailableFoods() {
        return availableFoods;
    }

    public void setAvailableFoods(int availableFoods) {
        this.availableFoods = availableFoods;
    }

    public List<Ghost> getGhostList() {
        return ghostList;
    }

    public void setGhostList(List<Ghost> ghostList) {
        this.ghostList = ghostList;
    }

    public PacMan getPacMan() {
        return pacMan;
    }

    public void setPacMan(PacMan pacMan) {
        this.pacMan = pacMan;
    }

    public void ghostMove() {
        for (Ghost ghost : ghostList) {
            if(ghost.routerPlan == null || ghost.routerPlan.isEmpty()){
                ghost.setPlan(this);
            }
            ghost.move();
        }
    }

    public void pacmanMove() {
        if(pacMan.routerPlan == null || pacMan.routerPlan.isEmpty()){
            pacMan.setPlan(this);
        }
        pacMan.move();
    }
}
