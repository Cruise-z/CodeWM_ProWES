"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.
This script constructs a CaroGame, plays the exact canonical sequence,
prints the final game status, and exits.
"""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move sequence and print final status."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence: X places stones at positions (7, i) for i in range(9)
    # This forms a horizontal line that results in X winning on the 9th move
    moves = [(7, i) for i in range(9)]
    
    # Play the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()