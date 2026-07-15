import { createClient } from 'graphql-sse'

const GRAPHQL_URL = 'http://localhost:8080/graphql'

const GAME_FIELDS = `
  id
  homeTeam { id name flag fifaCode }
  awayTeam { id name flag fifaCode }
  homeTeamLabel
  awayTeamLabel
  homeScore
  awayScore
  group
  matchday
  localDate
  finished
  timeElapsed
  type
`

export async function fetchGames() {
  const response = await fetch(GRAPHQL_URL, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ query: `{ games { ${GAME_FIELDS} } }` }),
  })
  const { data, errors } = await response.json()
  if (errors) {
    throw new Error(errors[0].message)
  }
  return data.games
}

const sseClient = createClient({ url: GRAPHQL_URL })

export function subscribeToGames(onGames, onError) {
  return sseClient.subscribe(
    { query: `subscription { liveGames { ${GAME_FIELDS} } }` },
    {
      next: ({ data }) => onGames(data.liveGames),
      error: onError,
      complete: () => {},
    },
  )
}
