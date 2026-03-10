import { StartGameRequest, StartGameResponse, GameStateDto, StepResultDto, AgentsResponse } from '../types/game';

const API_BASE = 'http://localhost:8080/api';

export const gameApi = {
  async startGame(req: StartGameRequest): Promise<StartGameResponse> {
    const res = await fetch(`${API_BASE}/game/start`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(req),
    });
    if (!res.ok) throw new Error('Failed to start game');
    return res.json();
  },

  async getState(sessionId: string): Promise<GameStateDto> {
    const res = await fetch(`${API_BASE}/game/${sessionId}/state`);
    if (!res.ok) throw new Error('Failed to get state');
    return res.json();
  },

  async tick(sessionId: string): Promise<StepResultDto> {
    const res = await fetch(`${API_BASE}/game/${sessionId}/tick`, { method: 'POST' });
    if (!res.ok) throw new Error('Failed to tick');
    return res.json();
  },

  async step(sessionId: string, n: number): Promise<StepResultDto> {
    const res = await fetch(`${API_BASE}/game/${sessionId}/step?n=${n}`, { method: 'POST' });
    if (!res.ok) throw new Error('Failed to step');
    return res.json();
  },

  async togglePause(sessionId: string): Promise<{ paused: boolean }> {
    const res = await fetch(`${API_BASE}/game/${sessionId}/pause`, { method: 'POST' });
    if (!res.ok) throw new Error('Failed to pause');
    return res.json();
  },

  async reset(sessionId: string): Promise<GameStateDto> {
    const res = await fetch(`${API_BASE}/game/${sessionId}/reset`, { method: 'POST' });
    if (!res.ok) throw new Error('Failed to reset');
    return res.json();
  },

  async deleteSession(sessionId: string): Promise<void> {
    await fetch(`${API_BASE}/game/${sessionId}`, { method: 'DELETE' });
  },

  async getMaps(): Promise<string[]> {
    const res = await fetch(`${API_BASE}/meta/maps`);
    if (!res.ok) throw new Error('Failed to get maps');
    return res.json();
  },

  async getAgents(): Promise<AgentsResponse> {
    const res = await fetch(`${API_BASE}/meta/agents`);
    if (!res.ok) throw new Error('Failed to get agents');
    return res.json();
  },
};
