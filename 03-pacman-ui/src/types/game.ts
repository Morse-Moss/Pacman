export interface CoordinateDto {
  x: number;
  y: number;
}

export interface VisualizationDto {
  traversedNodes: CoordinateDto[];
  routePath: CoordinateDto[];
  ghostTraversedNodes: CoordinateDto[];
}

export interface GameStateDto {
  sessionId: string;
  runStatus: string;
  message?: string;
  tickCount: number;
  paused: boolean;
  mapWidth: number;
  mapHeight: number;
  walls: boolean[][];
  foods: boolean[][];
  availableFoods: number;
  totalFoods: number;
  pacman: CoordinateDto;
  ghosts: CoordinateDto[];
  visualization: VisualizationDto;
}

export interface StartGameRequest {
  mapName: string;
  pacmanAgent: string;
  ghostAgent: string;
  depth: number;
}

export interface StartGameResponse {
  sessionId: string;
  state: GameStateDto;
}

export interface StepResultDto {
  sessionId: string;
  tickCount: number;
  runStatus: string;
  message?: string;
  state: GameStateDto;
}

export interface AgentsResponse {
  pacmanAgents: string[];
  ghostAgents: string[];
}
