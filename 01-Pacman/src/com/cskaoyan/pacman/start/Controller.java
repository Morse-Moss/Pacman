package com.cskaoyan.pacman.start;

import com.cskaoyan.pacman.config.GameParameter;
import com.cskaoyan.pacman.draw.GameFrame;
import com.cskaoyan.pacman.model.Coordinate;
import com.cskaoyan.pacman.model.Ghost;
import com.cskaoyan.pacman.status.GameStatus;
import com.cskaoyan.pacman.status.RunStatus;

import javax.swing.*;
import java.util.LinkedList;
import java.util.List;

/**
 * @ClassName Controller
 * @Version V1.0
 **/
public class Controller {

    private RunStatus status = RunStatus.RUN;

    private String message;

    private GameStatus gameStatus;

    private GameFrame gameFrame;

    public void start() {
        // 传入的参数最终是来源于config.properties的 -> 游戏地图的名字
        // 用来构造游戏状态 -> 游戏状态中包含什么？
        this.gameStatus = new GameStatus(GameParameter.gameMap);

        this.gameFrame = new GameFrame(gameStatus);

        redraw();
    }

    /**
     * 核心思想： while死循环，不断让Pacman和幽灵交替移动
     *          交替移动的过程中，判断游戏是否结束(gameStatusCheck) -> (撞墙walls,食物吃完availableFoods,幽灵和pacman相遇)
     *          判断游戏该结束了，更新游戏的状态为OVER
     *          游戏状态为OVER中断while循环
     */
    private void redraw() {
        int sleepTime = GameParameter.timedRedraw;
        try {
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        boolean pacmanMove = true;
        while (true){
            // 再有幽灵的情况下，幽灵和Pacman交替移动
            if(gameStatus.ghostList.size() > 0 && !pacmanMove){
                gameStatus.ghostMove();
            }else {
                gameStatus.pacmanMove();
            }
            pacmanMove = !pacmanMove;

            //窗体重绘
            gameFrame.repaint();

            try {
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            //游戏状态检查
            gameStatusCheck(gameStatus);

            switch (status){
                case RUN:
                    this.status = RunStatus.RUN;
                    break;

                case OVER:
                    if (message != null && message.length() > 1){
                        JOptionPane.showMessageDialog(null, new JLabel(message));
                    }
                    try {
                        Thread.sleep(200);
                        gameFrame.repaint();
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    // 游戏结束: 关闭窗体, 把当前这次游戏结束
                    gameFrame.close();
                    return; // 如果是Over，结束这个while遍历，游戏结束
            }
        }
    }

    private void gameStatusCheck(GameStatus gameStatus) {
        // pacman的横纵坐标 x,y
        Coordinate pacmanCoordinate = gameStatus.pacMan.coordinate;
        if (gameStatus.walls[pacmanCoordinate.x][pacmanCoordinate.y]){
            this.message = "<html><h1>pacman撞墙了 </h2></html>";
            this.status = RunStatus.OVER;
            return;
        }


        // 把幽灵的坐标取出来, 检测这个坐标位置是否有墙
        List<Ghost> ghostList = gameStatus.ghostList;
        for (Ghost ghost : ghostList) {
            Coordinate coordinate = ghost.coordinate;
            if (gameStatus.walls[coordinate.x][coordinate.y]){
                this.message = "<html><h1>幽灵撞墙了</h2></html>";
                this.status = RunStatus.OVER;
                return;
            }
        }

        // 判断幽灵是否和pacman相遇
        for (Ghost ghost : ghostList) {
            Coordinate coordinate = ghost.coordinate;
            if (coordinate.equals(pacmanCoordinate)){

                this.message = "<html><h1>你的pacman被吃掉了</h2></html>";
                this.status = RunStatus.OVER;
                return;
            }
        }


        // 判断pacman是否是遇到食物 -> 食物吃掉
        if (gameStatus.foods[pacmanCoordinate.x][pacmanCoordinate.y]){

            gameStatus.foods[pacmanCoordinate.x][pacmanCoordinate.y] = false;
//            scoreTag += Parameters.foodScores;
            gameStatus.availableFoods--;

            this.status = RunStatus.RUN;
            //return;
        }

        // 食物是否吃完了
        if (gameStatus.availableFoods < 1){
            this.message = "<html><h1>食物吃完, 游戏结束</h2></html>";
            this.status = RunStatus.OVER;
        }
    }

}
