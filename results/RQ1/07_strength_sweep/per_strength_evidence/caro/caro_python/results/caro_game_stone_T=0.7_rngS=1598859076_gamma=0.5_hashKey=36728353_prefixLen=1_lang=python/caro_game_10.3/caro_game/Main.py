"""Demonstration script for the Caro game using the canonical nine-move sequence.

Executes a predetermined series of moves to trigger a horizontal win
by player 'X' as the ninth move, printing a single final status line.
"""
from caro import CaroGame, Player
from caro.errors import GameOverError

def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Create the Caro game with a 15x15 board and X as the starting player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute predefined canonical sequence of moves
    moves = [
        (7, 6),
        (7, 7),  # First two moves by X
        (7, 4),
        (7, 5),  # First two moves by O
        (7, 8),
        (7, 9),  # Third X, O
        (7, 3), 
        (7, 10),
        (7, 11),  # Ninth X wins horizontal line
    ]
    
    for row, col in moves:
        try:
           game.move(row, col)
        except GameOverError:
           # Game shouldn't end early in this predictable demo
           raise RuntimeError(f"Expected GameOverError only at the very final move, not at move {row},{col}")
    
    print(f"Status: {game.status().value}")
    
if __name__ == "__main__":
   # Execute demo once and print final result
    run_demo()