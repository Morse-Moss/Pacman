package com.cskaoyan.pacmanapi.dto;

import lombok.Data;
import java.util.List;

@Data
public class VisualizationDto {
    public List<CoordinateDto> traversedNodes;
    public List<CoordinateDto> routePath;
    public List<CoordinateDto> ghostTraversedNodes;
}
