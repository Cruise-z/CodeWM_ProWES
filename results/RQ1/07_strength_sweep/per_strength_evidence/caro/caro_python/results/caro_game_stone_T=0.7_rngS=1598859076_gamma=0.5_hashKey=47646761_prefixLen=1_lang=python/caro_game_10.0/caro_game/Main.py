"""
Entry point for running the canonical nine-move demo of the CaroGame.

This script executes a predetermined sequence of nine moves that results
in a horizontal win for player X. It initializes a CaroGame, plays
these moves, and outputs the final game status.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence that results in an X win.
    
    This method performs the exact sequence:
    1. Player X places stone at (0, 0)
    2. Player O places stone at (0, 1)
    3. Player X places stone at (0, 2)
    4. Player O places stone at (0, 3)
    5. Player X places stone at (0, 4)
    6. Player O places stone at (0, 5)
    7. Player X places stone at (0, 6)
    8. Player O places stone at (0, 7)
    9. Player X places stone at (0, 8) - wins horizontal line
        
    This produces a definitive win for X and demonstrates the
    game mechanics with fixed, predictable input.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().name}")


if__name__ == "__main__":
    run_demo()