package com.cskaoyan.pacman.draw;

import com.cskaoyan.pacman.status.GameStatus;

import java.awt.*;

/**
 * @ClassName GameComponent
 * @Version V1.0
 **/
public interface DrawComponent {

    void draw(Graphics g, GameStatus status);

}
