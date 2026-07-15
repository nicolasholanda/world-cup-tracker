import GameCard from './GameCard'

export default function StageSection({ title, games }) {
  return (
    <section className="stage">
      <h2>{title}</h2>
      <div className="stage-games">
        {games.map(game => (
          <GameCard key={game.id} game={game} />
        ))}
      </div>
    </section>
  )
}
