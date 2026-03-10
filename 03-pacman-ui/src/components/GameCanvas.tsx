import { useEffect, useRef } from 'react';
import { GameStateDto } from '../types/game';

const CELL_SIZE = 30;

interface Props {
  state: GameStateDto;
}

export default function GameCanvas({ state }: Props) {
  const canvasRef = useRef<HTMLCanvasElement>(null);

  useEffect(() => {
    const canvas = canvasRef.current;
    if (!canvas) return;

    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    const width = state.mapWidth * CELL_SIZE;
    const height = state.mapHeight * CELL_SIZE;
    canvas.width = width;
    canvas.height = height;

    // Clear
    ctx.fillStyle = '#000';
    ctx.fillRect(0, 0, width, height);

    // Coordinate transform: engine uses bottom-left origin, canvas uses top-left
    const toCanvasY = (y: number) => (state.mapHeight - 1 - y) * CELL_SIZE;

    // Draw walls
    ctx.fillStyle = '#1e3a8a';
    for (let x = 0; x < state.mapWidth; x++) {
      for (let y = 0; y < state.mapHeight; y++) {
        if (state.walls[x][y]) {
          ctx.fillRect(x * CELL_SIZE, toCanvasY(y), CELL_SIZE, CELL_SIZE);
        }
      }
    }

    // Draw foods
    ctx.fillStyle = '#fbbf24';
    for (let x = 0; x < state.mapWidth; x++) {
      for (let y = 0; y < state.mapHeight; y++) {
        if (state.foods[x][y]) {
          const cx = x * CELL_SIZE + CELL_SIZE / 2;
          const cy = toCanvasY(y) + CELL_SIZE / 2;
          ctx.beginPath();
          ctx.arc(cx, cy, 4, 0, Math.PI * 2);
          ctx.fill();
        }
      }
    }

    // Draw pacman
    ctx.fillStyle = '#facc15';
    const px = state.pacman.x * CELL_SIZE + CELL_SIZE / 2;
    const py = toCanvasY(state.pacman.y) + CELL_SIZE / 2;
    ctx.beginPath();
    ctx.arc(px, py, CELL_SIZE / 2 - 2, 0, Math.PI * 2);
    ctx.fill();

    // Draw ghosts
    ctx.fillStyle = '#ef4444';
    state.ghosts.forEach(g => {
      const gx = g.x * CELL_SIZE + CELL_SIZE / 2;
      const gy = toCanvasY(g.y) + CELL_SIZE / 2;
      ctx.beginPath();
      ctx.arc(gx, gy, CELL_SIZE / 2 - 2, 0, Math.PI * 2);
      ctx.fill();
    });
  }, [state]);

  return (
    <canvas
      ref={canvasRef}
      style={{
        border: '2px solid #0f3460',
        borderRadius: '8px',
        imageRendering: 'pixelated',
      }}
    />
  );
}
