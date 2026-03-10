package com.cskaoyan.pacmanapi.dto;

import lombok.Data;

@Data
public class StepResultDto {
    public String sessionId;
    public int tickCount;
    public String runStatus;
    public String message;
    public GameStateDto state;
}
