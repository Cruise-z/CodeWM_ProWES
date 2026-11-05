"""Entrypoint for the canonical Caro game demo.

This script demonstrates the standard nine-move sequence leading to
an X win in the top horizontal row. It constructs a CaroGame with
default parameters (15x15 board, X as first player), executes the
canonical moves, and prints the final status once.
"""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define the canonical moves for a horizontal X win on the 9th move
    canonical_moves: Final[list[tuple[int, int]]] = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    # Play the canonical moves
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()