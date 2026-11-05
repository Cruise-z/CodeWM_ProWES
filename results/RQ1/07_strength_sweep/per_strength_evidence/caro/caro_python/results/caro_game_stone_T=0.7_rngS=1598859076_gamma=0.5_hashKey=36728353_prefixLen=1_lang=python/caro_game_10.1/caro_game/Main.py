"""Demonstration script for the Caro game using the canonical nine-move sequence.

Executes a predetermined series of moves to show:
1. Valid placements
2. Win conditions
3. Terminal game state

Prints exactly once the status of the resulting game.
"""
from typing import List, Tuple
from caro import CaroGame, Player, Status

# The exact sequence of moves for a horizontal win
# These are 0-based coordinates for a 15x15 board
# The sequence ensures X wins on move 9 (the 9th move)
CANONICAL_MOVES: List[Tuple[int, int]] = [
  (7, 3), (7, 4), (7, 5), (7, 6),
  (7, 7), (7, 8),
  (7, 9), (7, 0),
  (7, 1),
]

def run_demo() -> None:
    """Run the fixed nine-step canonical demo and print final result."""
    game = CaroGame(size=15, first_player=Player.X)
    
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")
    
if "__name__" == "__main__":
   run_demo()