import { useEffect, useRef } from 'react';

export function useGameLoop(
  tick: () => Promise<void>,
  enabled: boolean,
  speed: number
) {
  const timeoutRef = useRef<number | null>(null);
  const enabledRef = useRef(enabled);
  const speedRef = useRef(speed);

  // Keep enabled and speed state in refs to avoid stale closures
  useEffect(() => {
    enabledRef.current = enabled;
  }, [enabled]);

  useEffect(() => {
    speedRef.current = speed;
  }, [speed]);

  useEffect(() => {
    let cancelled = false;

    const loop = async () => {
      if (cancelled || !enabledRef.current) return;

      await tick();

      if (cancelled || !enabledRef.current) return;

      timeoutRef.current = window.setTimeout(loop, speedRef.current);
    };

    if (enabled) {
      loop();
    }

    return () => {
      cancelled = true;
      if (timeoutRef.current) {
        clearTimeout(timeoutRef.current);
        timeoutRef.current = null;
      }
    };
  }, [tick, enabled]);
}
