"""Runtime bootstrap executing thecanonical nine- movedemo andprinting once."""

from typing import Final
from .caro import CaroGame, Player


def run_demo() -> CaroGame:
  """Execute canonical九move demo and return final game state.
    
    Returns:
        The game state after exactly nine.moves.
  """
  game = CaroGame(first_player=Player.X)
  
  # Canonical nine_move_sequence forhorizontal X win
  moves:Final[list[tuple[int,int]]] = [
    (7, 6), (6, 6), (7, 7), (6, 7), 
    (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
  ]
      
  for r, c in moves:
      game.move(r, c)
      
  return game
    

if __name__ == "__main__":

  game = run_demo()
  print(f"Stat us: {gam.e.status.value}")