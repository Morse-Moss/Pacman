package com.cskaoyan.pacman.draw;

import com.cskaoyan.pacman.status.GameStatus;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.LinkedList;

public class CustomKeyListener implements KeyListener {
    // 从GameFrame中传过来,它和Agent中的getPlan方法中的形参gameStatus是同一个对象
    GameStatus gameStatus;

    public CustomKeyListener(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    // 按下按键的时候会执行的方法 -> 每次按键都会执行keyPressed方法
    // keyPressed方法方法中执行了按键，这个按键要给到PacmanManual中的getPlan方法
    // gameStatus中增加一个保存按键位置的队列
    @Override
    public void keyPressed(KeyEvent keyEvent) {
        // 要能够区分出来按的是什么键
        // 每一个按键都有自己的独立的keyCode，不同的按键的keyCode是不一样的
        //System.out.println("按键" + keyEvent.getKeyCode());

        // keyBoardQueue这个对象就是gameStatus中用来连接listener和agent的桥梁
        LinkedList<Position> keyBoardQueue = gameStatus.keyBoardQueue;
        LinkedList<Position> ghostKeyBoardQueue = gameStatus.ghostKeyBoardQueue;
        switch (keyEvent.getKeyCode()) {
            case KeyEvent.VK_UP:
                System.out.println("按键↑");
                keyBoardQueue.offer(Position.UP);
                break;
            case KeyEvent.VK_DOWN:
                System.out.println("按键↓");
                keyBoardQueue.offer(Position.DOWN);
                break;
            case KeyEvent.VK_LEFT:
                System.out.println("按键←");
                keyBoardQueue.offer(Position.LEFT);
                break;
            case KeyEvent.VK_RIGHT:
                System.out.println("按键→");
                keyBoardQueue.offer(Position.RIGHT);
                break;
            case KeyEvent.VK_W:
                System.out.println("按键W");
                ghostKeyBoardQueue.offer(Position.UP);
                break;
            case KeyEvent.VK_S:
                System.out.println("按键S");
                ghostKeyBoardQueue.offer(Position.DOWN);
                break;
            case KeyEvent.VK_A:
                System.out.println("按键A");
                ghostKeyBoardQueue.offer(Position.LEFT);
                break;
            case KeyEvent.VK_D:
                System.out.println("按键D");
                ghostKeyBoardQueue.offer(Position.RIGHT);
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {

    }
}
