"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
  """Execute the canonical nine-move horizontal X win scenario.

  Returns:
      A game instance in X_WON状态 after exactly nine moves.
  """
  game = CaroGame(first_player=Player.X)
  
  # Canonical nine-move horizontal winning sequence for X
  moves: List[tuple[int, int]] = [
    (7, 3), (6, 3), (7, 2), (6, 2), (7, 1), (6, 1), (7, 0), (6, 0), (7, 4)
  ]
  
  for row, col in moves:
    game.move(row, col)
  
  return game


if __name__ == "__main__":
  game = run_demo()
  print(f"Status: {game.status().value}")