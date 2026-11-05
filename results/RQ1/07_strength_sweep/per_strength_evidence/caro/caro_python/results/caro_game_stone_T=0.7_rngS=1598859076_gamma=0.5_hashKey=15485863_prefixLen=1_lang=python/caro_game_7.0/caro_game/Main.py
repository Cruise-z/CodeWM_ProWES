"""Entrypoint for the canonical Caro game demo.

This script demonstrates the standard nine-move sequence leading to
an X win in horizontal formation on a 15x15 board.
The game state is printed once after all moves are executed.
"""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The demo performs nine moves in succession:
    1. X plays (7, 7) - central opening
    2. O plays (7, 8) - counter-position
    3. X plays (7, 6) - horizontal extension
    4. O plays (7, 9) - counter-position
    5. X plays (7, 5) - horizontal extension
    6. O plays (7, 10) - counter-position
    7. X plays (7, 4) - horizontal extension
    8. O plays (7, 11) - counter-position
    9. X plays (7, 3) - horizontal extension to win
    
    Returns:
        CaroGame instance in X_WON status
    """
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Sequence of nine moves leading to horizontal X win
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X central
        (7, 8),  # Move 2: O
        (7, 6),  # Move 3: X
        (7, 9),  # Move 4: O
        (7, 5),  # Move 5: X
        (7, 10), # Move 6: O
        (7, 4),  # Move 7: X
        (7, 11), # Move 8: O
        (7, 3),  # Move 9: X - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game: Final[CaroGame] = run_demo()
    print(f"Status: {final_game.status().value}")