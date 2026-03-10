import { useState, useCallback } from 'react';
import { gameApi } from '../api/gameApi';
import { GameStateDto, StartGameRequest } from '../types/game';

export function useGameState() {
  const [state, setState] = useState<GameStateDto | null>(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState<string | null>(null);

  const startGame = useCallback(async (req: StartGameRequest) => {
    setLoading(true);
    setError(null);
    try {
      const res = await gameApi.startGame(req);
      setState(res.state);
      return res.sessionId;
    } catch (e: any) {
      setError(e.message);
      throw e;
    } finally {
      setLoading(false);
    }
  }, []);

  const tick = useCallback(async () => {
    if (!state?.sessionId) return;
    try {
      const res = await gameApi.tick(state.sessionId);
      setState(res.state);
    } catch (e: any) {
      setError(e.message);
    }
  }, [state?.sessionId]);

  const step = useCallback(async (n: number) => {
    if (!state?.sessionId) return;
    try {
      const res = await gameApi.step(state.sessionId, n);
      setState(res.state);
    } catch (e: any) {
      setError(e.message);
    }
  }, [state?.sessionId]);

  const togglePause = useCallback(async () => {
    if (!state?.sessionId) return;
    try {
      await gameApi.togglePause(state.sessionId);
      setState(prev => prev ? { ...prev, paused: !prev.paused } : null);
    } catch (e: any) {
      setError(e.message);
    }
  }, [state?.sessionId]);

  const reset = useCallback(async () => {
    if (!state?.sessionId) return;
    try {
      const newState = await gameApi.reset(state.sessionId);
      setState(newState);
    } catch (e: any) {
      setError(e.message);
    }
  }, [state?.sessionId]);

  return { state, loading, error, startGame, tick, step, togglePause, reset };
}
