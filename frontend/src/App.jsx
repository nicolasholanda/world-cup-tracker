import { useEffect, useMemo, useState } from 'react'
import { fetchGames, subscribeToGames } from './api'
import StageSection from './components/StageSection'

const STAGES = [
  { key: 'final', label: 'Final' },
  { key: 'third', label: 'Third place' },
  { key: 'sf', label: 'Semifinals' },
  { key: 'qf', label: 'Quarter-finals' },
  { key: 'r16', label: 'Round of 16' },
  { key: 'r32', label: 'Round of 32' },
  { key: 'group', label: 'Group stage' },
]

function stageKey(game) {
  return game.type?.toLowerCase() ?? 'group'
}

function gameTime(game) {
  const time = Date.parse(game.localDate)
  return Number.isNaN(time) ? 0 : time
}

export default function App() {
  const [games, setGames] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)

  useEffect(() => {
    fetchGames()
      .then(setGames)
      .catch(e => setError(e.message))
      .finally(() => setLoading(false))
    return subscribeToGames(setGames, e =>
      setError(e instanceof Error ? e.message : 'Live updates unavailable'))
  }, [])

  const sections = useMemo(() => {
    const byStage = Map.groupBy(games, stageKey)
    const knownKeys = STAGES.map(stage => stage.key)
    const unknown = [...byStage.keys()]
      .filter(key => !knownKeys.includes(key))
      .map(key => ({ key, label: key }))
    return [...STAGES, ...unknown]
      .map(stage => ({
        ...stage,
        games: (byStage.get(stage.key) ?? []).sort((a, b) => gameTime(a) - gameTime(b)),
      }))
      .filter(stage => stage.games.length > 0)
  }, [games])

  return (
    <div className="app">
      <header>
        <h1>World Cup 2026</h1>
      </header>
      {error && <div className="banner error">{error}</div>}
      {loading && <div className="banner">Loading games...</div>}
      {sections.map(stage => (
        <StageSection key={stage.key} title={stage.label} games={stage.games} />
      ))}
    </div>
  )
}
