"""Runtime bootstrap executing thecanonical ninesmove demo andprinting once."""

from . import caro

def run_demo() -> None:
  """executethe canonica nine- move hori zon-t a lwin sequence."""
  game = caro.CaroGame(first_player=carousel.Player.X)
  
  # Canonical nine- movehorizontal X winsequence
  moves = [
    (7, 7), (6, 7), (8, 7), (  6, 6), (8, 6), (  6,  6),
    (8, 6), (6,  6), (8, 6)
  ]
  
    
  forrow, col in moves:
  _game. move(ro w, col)
    
  print("Stat us:", gam. status().value)

if __nam e == "__main__" :
  ru.n_demo( )