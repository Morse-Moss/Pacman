import { GameStateDto } from '../types/game';

interface Props {
  state: GameStateDto | null;
}

export default function ScoreBoard({ state }: Props) {
  if (!state) return null;

  return (
    <div style={{
      background: '#16213e',
      padding: '16px',
      borderRadius: '8px',
      display: 'flex',
      gap: '24px',
      fontSize: '14px',
    }}>
      <div>
        <span style={{ color: '#aaa' }}>Foods: </span>
        <span style={{ fontWeight: 'bold', color: '#fbbf24' }}>
          {state.availableFoods} / {state.totalFoods}
        </span>
      </div>
      <div>
        <span style={{ color: '#aaa' }}>Ticks: </span>
        <span style={{ fontWeight: 'bold' }}>{state.tickCount}</span>
      </div>
      <div>
        <span style={{ color: '#aaa' }}>Status: </span>
        <span style={{
          fontWeight: 'bold',
          color: state.runStatus === 'RUN' ? '#10b981' : '#ef4444'
        }}>
          {state.runStatus}
        </span>
      </div>
      {state.message && (
        <div style={{ color: '#f59e0b', fontWeight: 'bold' }}>
          {state.message}
        </div>
      )}
    </div>
  );
}
