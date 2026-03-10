package com.cskaoyan.pacmanapi.dto;

import lombok.Data;

@Data
public class CoordinateDto {
    public int x;
    public int y;

    public CoordinateDto(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
