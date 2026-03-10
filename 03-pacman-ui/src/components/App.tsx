import { useState, useEffect } from 'react';
import { useGameState } from '../hooks/useGameState';
import { useGameLoop } from '../hooks/useGameLoop';
import GameCanvas from './GameCanvas';
import PathOverlay from './PathOverlay';
import ControlPanel from './ControlPanel';
import AlgorithmSelector from './AlgorithmSelector';
import MapSelector from './MapSelector';
import ScoreBoard from './ScoreBoard';

export default function App() {
  const { state, loading, error, startGame, tick, step, togglePause, reset } = useGameState();

  const [mapName, setMapName] = useState('10_battle');
  const [pacmanAgent, setPacmanAgent] = useState('PacmanMiniMax');
  const [ghostAgent, setGhostAgent] = useState('GhostChasePacman2');
  const [depth] = useState(7);
  const [speed, setSpeed] = useState(200);
  const [autoPlay, setAutoPlay] = useState(false);

  const playing = state !== null;
  const gameOver = state?.runStatus === 'OVER';
  const shouldTick = playing && !gameOver && !state.paused && autoPlay;

  useGameLoop(tick, shouldTick, speed);

  // Keyboard shortcuts
  useEffect(() => {
    const handleKeyPress = (e: KeyboardEvent) => {
      if (!playing) return;

      // Space: toggle pause
      if (e.code === 'Space') {
        e.preventDefault();
        handlePause();
      }
      // Arrow Right or N: step forward
      else if ((e.code === 'ArrowRight' || e.code === 'KeyN') && !autoPlay) {
        e.preventDefault();
        handleStep();
      }
      // R: reset
      else if (e.code === 'KeyR' && e.ctrlKey) {
        e.preventDefault();
        handleReset();
      }
    };

    window.addEventListener('keydown', handleKeyPress);
    return () => window.removeEventListener('keydown', handleKeyPress);
  }, [playing, autoPlay, state?.paused]);

  const handleStart = async () => {
    // Stop current game loop before starting new game
    setAutoPlay(false);
    await startGame({ mapName, pacmanAgent, ghostAgent, depth });
    setAutoPlay(true);
  };

  const handlePause = async () => {
    await togglePause();
    setAutoPlay(prev => !prev);
  };

  const handleStep = async () => {
    setAutoPlay(false);
    await step(1);
  };

  const handleReset = async () => {
    await reset();
    setAutoPlay(true);
  };

  const handleBackToMenu = () => {
    window.location.reload();
  };

  return (
    <div style={{
      minHeight: '100vh',
      padding: '32px',
      display: 'flex',
      flexDirection: 'column',
      gap: '24px',
      alignItems: 'center',
    }}>
      <h1 style={{ fontSize: '32px', fontWeight: 'bold', color: '#facc15' }}>
        Pacman AI Visualizer
      </h1>

      {!playing && (
        <div style={{
          background: '#16213e',
          padding: '24px',
          borderRadius: '12px',
          display: 'flex',
          flexDirection: 'column',
          gap: '16px',
          minWidth: '400px',
          opacity: loading ? 0.6 : 1,
          pointerEvents: loading ? 'none' : 'auto',
        }}>
          {loading && (
            <div style={{
              position: 'absolute',
              top: '50%',
              left: '50%',
              transform: 'translate(-50%, -50%)',
              background: 'rgba(0,0,0,0.8)',
              padding: '20px 40px',
              borderRadius: '8px',
              color: '#facc15',
              fontSize: '14px',
              fontWeight: 'bold',
              zIndex: 10
            }}>
              正在初始化游戏...
            </div>
          )}
          <MapSelector mapName={mapName} onMapChange={setMapName} disabled={loading} />
          <AlgorithmSelector
            pacmanAgent={pacmanAgent}
            ghostAgent={ghostAgent}
            onPacmanChange={setPacmanAgent}
            onGhostChange={setGhostAgent}
            disabled={loading}
          />
          <div style={{ display: 'flex', alignItems: 'center', gap: '12px' }}>
            <label style={{ fontSize: '13px' }}>Speed:</label>
            <input
              type="range"
              min="50"
              max="500"
              step="50"
              value={speed}
              onChange={e => setSpeed(Number(e.target.value))}
              style={{ flex: 1 }}
              disabled={loading}
            />
            <span style={{ fontSize: '13px', minWidth: '60px' }}>{speed}ms</span>
          </div>
          <ControlPanel
            playing={false}
            paused={false}
            gameOver={false}
            speed={speed}
            onStart={handleStart}
            onPause={() => {}}
            onStep={() => {}}
            onReset={() => {}}
            onSpeedChange={setSpeed}
          />
        </div>
      )}

      {error && (
        <div style={{
          color: '#ef4444',
          background: '#1a1a2e',
          padding: '16px 20px',
          borderRadius: '8px',
          border: '1px solid #ef4444',
          maxWidth: '500px',
          display: 'flex',
          flexDirection: 'column',
          gap: '8px'
        }}>
          <div style={{ fontWeight: 'bold', fontSize: '14px' }}>错误</div>
          <div style={{ fontSize: '13px' }}>{error}</div>
          <button
            onClick={() => window.location.reload()}
            style={{
              marginTop: '8px',
              background: '#ef4444',
              color: '#fff',
              padding: '6px 12px',
              fontSize: '13px',
              borderRadius: '4px',
              cursor: 'pointer',
              border: 'none',
              alignSelf: 'flex-start'
            }}
          >
            刷新页面
          </button>
        </div>
      )}

      {state && (
        <>
          <ScoreBoard state={state} />
          <div style={{
            background: '#16213e',
            padding: '24px',
            borderRadius: '12px',
            display: 'flex',
            flexDirection: 'column',
            gap: '16px',
            minWidth: '400px',
          }}>
            <MapSelector mapName={mapName} onMapChange={setMapName} disabled={false} />
            <AlgorithmSelector
              pacmanAgent={pacmanAgent}
              ghostAgent={ghostAgent}
              onPacmanChange={setPacmanAgent}
              onGhostChange={setGhostAgent}
              disabled={false}
            />
            <button
              onClick={handleStart}
              style={{
                background: '#10b981',
                color: '#fff',
                padding: '10px 20px',
                fontSize: '14px',
                borderRadius: '6px',
                cursor: 'pointer',
                border: 'none',
              }}
            >
              应用新设置
            </button>
          </div>
          <div style={{ display: 'flex', gap: '12px', alignItems: 'center', flexWrap: 'wrap' }}>
            <button
              onClick={handleBackToMenu}
              style={{
                background: '#6b7280',
                color: '#fff',
                padding: '8px 16px',
                fontSize: '14px',
                borderRadius: '6px',
                cursor: 'pointer',
                border: 'none',
              }}
            >
              返回主界面
            </button>
            <div style={{
              fontSize: '12px',
              color: '#9ca3af',
              display: 'flex',
              gap: '12px',
              flexWrap: 'wrap'
            }}>
              <span>快捷键: </span>
              <span><kbd style={{ background: '#374151', padding: '2px 6px', borderRadius: '3px' }}>Space</kbd> 暂停/继续</span>
              <span><kbd style={{ background: '#374151', padding: '2px 6px', borderRadius: '3px' }}>→</kbd> 单步</span>
              <span><kbd style={{ background: '#374151', padding: '2px 6px', borderRadius: '3px' }}>Ctrl+R</kbd> 重置</span>
            </div>
          </div>
          <ControlPanel
            playing={true}
            paused={state.paused}
            gameOver={gameOver}
            speed={speed}
            onStart={() => {}}
            onPause={handlePause}
            onStep={handleStep}
            onReset={handleReset}
            onSpeedChange={setSpeed}
          />
          <div style={{ position: 'relative' }}>
            <GameCanvas state={state} />
            <PathOverlay state={state} />
          </div>
        </>
      )}
    </div>
  );
}
