package com.cskaoyan.pacman.draw;

import com.cskaoyan.pacman.config.GameParameter;
import com.cskaoyan.pacman.status.GameStatus;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * @ClassName GameFrame
 * @Version V1.0
 **/
public class GameFrame extends JFrame {

    public int x;

    public int y;

    public int ratio;

    public GamePanel gamePanel;

    public GameFrame(GameStatus gameStatus) {
        this.x = gameStatus.xNum;
        this.y = gameStatus.yNum;

        //缩放/扩放比率
        this.ratio = GameParameter.ratio;
        //设置标题的名称
        setTitle("PacMan");
        //设置默认的关闭方式
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置窗体的大小
        setSize(x * ratio + 45, y * ratio + 90);
        //窗体居中
        setLocationRelativeTo(null);
        //设置窗体最小大小
        setMinimumSize(getSize());
        //是否显示窗体
        setVisible(true);


        //设置一个面板，用来实际的显示
        setLayout(new GridBagLayout());
        gamePanel = new GamePanel(gameStatus);
        gamePanel.setPreferredSize(new Dimension(x * ratio, y * ratio));
        add(gamePanel, new GridBagConstraints());

        // 游戏窗口中要能够监听到按键事件 -> 按了键要告诉别人
        // 监听器：发了什么事件，触发什么事件
        // 1. 增加KeyListener，增加监听器(implements KeyListener)
        //    a. 写匿名内部类
        //    b. 或写一个类，实现KeyListener接口


        // 这里有一个参数gameStatus ，和Agent中的getPlan方法中的形参gameStatus是同一个对象
        addKeyListener(new CustomKeyListener(gameStatus));

    }

    public void close() {
        dispose();
    }
}
