function formatDate(value) {
  const date = new Date(value)
  if (Number.isNaN(date.getTime())) {
    return value
  }
  return date.toLocaleString([], {
    weekday: 'short',
    day: '2-digit',
    month: '2-digit',
    hour: '2-digit',
    minute: '2-digit',
  })
}

function TeamRow({ team, label, score, winner }) {
  return (
    <div className={`team-row${winner ? ' winner' : ''}`}>
      {team?.flag ? (
        <img className="flag" src={team.flag} alt="" />
      ) : (
        <span className="flag placeholder" />
      )}
      <span className="team-name">{team?.name ?? label}</span>
      {score != null && <span className="score">{score}</span>}
    </div>
  )
}

export default function GameCard({ game }) {
  const finished = game.finished?.toLowerCase() === 'true'
  const live = !finished && game.timeElapsed && game.timeElapsed !== 'notstarted'
  const showScore = finished || live
  const homeWins = finished && Number(game.homeScore) > Number(game.awayScore)
  const awayWins = finished && Number(game.awayScore) > Number(game.homeScore)

  return (
    <div className={`game-card${live ? ' live' : ''}`}>
      <div className="teams">
        <TeamRow
          team={game.homeTeam}
          label={game.homeTeamLabel}
          score={showScore ? game.homeScore : null}
          winner={homeWins}
        />
        <TeamRow
          team={game.awayTeam}
          label={game.awayTeamLabel}
          score={showScore ? game.awayScore : null}
          winner={awayWins}
        />
      </div>
      <div className="game-status">
        {finished ? (
          <span className="status-final">FT</span>
        ) : live ? (
          <span className="status-live">{game.timeElapsed}</span>
        ) : (
          <span className="status-date">{formatDate(game.localDate)}</span>
        )}
      </div>
    </div>
  )
}
