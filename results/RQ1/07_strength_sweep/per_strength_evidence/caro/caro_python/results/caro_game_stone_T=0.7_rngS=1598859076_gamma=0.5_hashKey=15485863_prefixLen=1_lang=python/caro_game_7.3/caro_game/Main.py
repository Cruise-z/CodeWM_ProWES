"""Entrypoint for the canonical Caro game demo.

This script executes the exact nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final status and exits.
"""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demo sequence.
    
    The sequence places stones horizontally for Player X,
    creating a continuous line of five stones at the ninth move,
    which triggers an X win.
    
    Returns:
        A CaroGame instance in X_WON status after nine moves.
    """
    # Create new game with default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame()
    
    # Define canonical moves for a horizontal win scenario
    # These are fixed coordinates that result in X winning on the 9th move
    moves: Final[list[tuple[int, int]]] = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Print the final status as a single output line
    print(f"Status: {final_game.status().value}")