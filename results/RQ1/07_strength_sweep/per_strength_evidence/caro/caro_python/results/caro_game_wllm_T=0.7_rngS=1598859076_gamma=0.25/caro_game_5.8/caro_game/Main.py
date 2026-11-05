"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.
This script constructs a CaroGame, plays the exact canonical sequence,
prints the final game status, and exits.
"""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move sequence that results in X winning."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence: 9 horizontal moves for X to win
    # X places stones at positions: (7, 3), (7, 4), (7, 5), (7, 6), (7, 7) 
    # Then O places stones at: (7, 0), (7, 1), (7, 2), (7, 8), (7, 9)
    # This results in X having exactly 5 in a row at the end and thus winning
    
    moves = [
        (7, 3),  # X
        (7, 0),  # O
        (7, 4),  # X
        (7, 1),  # O
        (7, 5),  # X
        (7, 2),  # O
        (7, 6),  # X
        (7, 8),  # O
        (7, 7),  # X - X wins here
    ]

    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()