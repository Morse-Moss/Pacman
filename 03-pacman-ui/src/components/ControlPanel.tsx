interface Props {
  playing: boolean;
  paused: boolean;
  gameOver: boolean;
  speed: number;
  onStart: () => void;
  onPause: () => void;
  onStep: () => void;
  onReset: () => void;
  onSpeedChange: (speed: number) => void;
}

export default function ControlPanel({
  playing,
  paused,
  gameOver,
  speed,
  onStart,
  onPause,
  onStep,
  onReset,
  onSpeedChange,
}: Props) {
  return (
    <div style={{ display: 'flex', gap: '12px', alignItems: 'center', flexWrap: 'wrap' }}>
      {!playing && (
        <button onClick={onStart} style={{ background: '#10b981', color: '#fff' }}>
          Start Game
        </button>
      )}
      {playing && !gameOver && (
        <button onClick={onPause} style={{ background: paused ? '#3b82f6' : '#f59e0b', color: '#fff' }}>
          {paused ? 'Resume' : 'Pause'}
        </button>
      )}
      {playing && (
        <button onClick={onStep} disabled={gameOver} style={{ background: '#8b5cf6', color: '#fff' }}>
          Step
        </button>
      )}
      {playing && (
        <button onClick={onReset} style={{ background: '#ef4444', color: '#fff' }}>
          Reset
        </button>
      )}
      {playing && !gameOver && (
        <div style={{ display: 'flex', gap: '8px', alignItems: 'center' }}>
          <label style={{ fontSize: '13px' }}>Speed:</label>
          <input
            type="range"
            min="50"
            max="500"
            step="50"
            value={speed}
            onChange={e => onSpeedChange(Number(e.target.value))}
            style={{ width: '120px' }}
          />
          <span style={{ fontSize: '12px', color: '#aaa' }}>{speed}ms</span>
        </div>
      )}
    </div>
  );
}
