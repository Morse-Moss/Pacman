import { useEffect, useState } from 'react';
import { gameApi } from '../api/gameApi';

interface Props {
  pacmanAgent: string;
  ghostAgent: string;
  onPacmanChange: (agent: string) => void;
  onGhostChange: (agent: string) => void;
  disabled: boolean;
}

export default function AlgorithmSelector({
  pacmanAgent,
  ghostAgent,
  onPacmanChange,
  onGhostChange,
  disabled,
}: Props) {
  const [pacmanAgents, setPacmanAgents] = useState<string[]>([]);
  const [ghostAgents, setGhostAgents] = useState<string[]>([]);

  useEffect(() => {
    gameApi.getAgents().then(res => {
      setPacmanAgents(res.pacmanAgents);
      setGhostAgents(res.ghostAgents);
    });
  }, []);

  return (
    <div style={{ display: 'flex', gap: '16px', alignItems: 'center' }}>
      <div>
        <label style={{ fontSize: '13px', marginRight: '8px' }}>Pacman:</label>
        <select value={pacmanAgent} onChange={e => onPacmanChange(e.target.value)} disabled={disabled}>
          {pacmanAgents.map(a => (
            <option key={a} value={a}>{a}</option>
          ))}
        </select>
      </div>
      <div>
        <label style={{ fontSize: '13px', marginRight: '8px' }}>Ghost:</label>
        <select value={ghostAgent} onChange={e => onGhostChange(e.target.value)} disabled={disabled}>
          {ghostAgents.map(a => (
            <option key={a} value={a}>{a}</option>
          ))}
        </select>
      </div>
    </div>
  );
}
