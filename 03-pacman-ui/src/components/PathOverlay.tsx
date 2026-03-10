import { useEffect, useRef } from 'react';
import { GameStateDto } from '../types/game';

const CELL_SIZE = 30;

interface Props {
  state: GameStateDto;
}

export default function PathOverlay({ state }: Props) {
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

    ctx.clearRect(0, 0, width, height);

    const toCanvasY = (y: number) => (state.mapHeight - 1 - y) * CELL_SIZE;

    // Draw traversed nodes (explored during search)
    ctx.fillStyle = 'rgba(238, 238, 0, 0.3)';
    state.visualization.traversedNodes.forEach(node => {
      ctx.fillRect(node.x * CELL_SIZE, toCanvasY(node.y), CELL_SIZE, CELL_SIZE);
    });

    // Draw ghost traversed nodes
    ctx.fillStyle = 'rgba(255, 100, 100, 0.2)';
    state.visualization.ghostTraversedNodes.forEach(node => {
      ctx.fillRect(node.x * CELL_SIZE, toCanvasY(node.y), CELL_SIZE, CELL_SIZE);
    });

    // Draw planned route path
    ctx.fillStyle = 'rgba(178, 236, 69, 0.5)';
    state.visualization.routePath.forEach(node => {
      ctx.fillRect(node.x * CELL_SIZE + 5, toCanvasY(node.y) + 5, CELL_SIZE - 10, CELL_SIZE - 10);
    });
  }, [state]);

  return (
    <canvas
      ref={canvasRef}
      style={{
        position: 'absolute',
        top: 0,
        left: 0,
        pointerEvents: 'none',
      }}
    />
  );
}
