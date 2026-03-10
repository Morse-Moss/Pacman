import { useEffect, useState } from 'react';
import { gameApi } from '../api/gameApi';

interface Props {
  mapName: string;
  onMapChange: (map: string) => void;
  disabled: boolean;
}

export default function MapSelector({ mapName, onMapChange, disabled }: Props) {
  const [maps, setMaps] = useState<string[]>([]);

  useEffect(() => {
    gameApi.getMaps().then(setMaps);
  }, []);

  return (
    <div>
      <label style={{ fontSize: '13px', marginRight: '8px' }}>Map:</label>
      <select value={mapName} onChange={e => onMapChange(e.target.value)} disabled={disabled}>
        {maps.map(m => (
          <option key={m} value={m}>{m}</option>
        ))}
      </select>
    </div>
  );
}
