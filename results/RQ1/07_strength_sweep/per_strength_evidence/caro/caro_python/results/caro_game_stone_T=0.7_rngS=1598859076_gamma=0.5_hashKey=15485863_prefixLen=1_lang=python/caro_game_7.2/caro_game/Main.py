"""Entrypoint for the canonical nine-move demonstration of the Caro game.

This script executes a fixed sequence of nine moves to demonstrate a
horizontal win for Player X. It constructs a CaroGame, makes the
canonical moves, and prints the final status before exiting.
"""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The demo performs nine moves in succession:
    1. X plays (7, 0) through (7, 4) - horizontal win
    2. O responds with (7, 5) 
    3. X plays (7, 6) through (7, 8) - completing the line
    
    Returns:
        A CaroGame instance in the final state (X_WON status).
    """
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Sequence of nine moves to create horizontal win for X
    moves: Final[list[tuple[int, int]]] = [
        (7, 0), (7, 5), (7, 1), (7, 6), (7, 2),
        (7, 7), (7, 3), (7, 8), (7, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game: Final[CaroGame] = run_demo()
    print(f"Status: {final_game.status().value}")