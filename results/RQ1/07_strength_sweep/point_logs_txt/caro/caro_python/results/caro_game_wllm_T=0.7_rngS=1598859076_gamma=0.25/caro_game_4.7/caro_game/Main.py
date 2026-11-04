"""
Entry point for the Caro game demonstration.
This script runs the canonical nine-move sequence that results in a horizontal win for Player X.
"""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demonstration that leads to X winning."""
    # Create a new game with default settings
    game = CaroGame()
    
    # Execute the exact canonical sequence that leads to X winning horizontally
    # Move positions: (row, col) where row=7, col=[0..8] to form a horizontal line
    moves = [(7, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()