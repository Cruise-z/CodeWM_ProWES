"""
Entry point for the Caro game demonstrating the canonical nine-move sequence.
This script constructs a CaroGame, plays the exact canonical sequence,
prints the final game status, and exits.
"""

from typing import NoReturn

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move sequence and print final status."""
    # Construct game with default 15x15 board and Player.X starting
    game = CaroGame()
    
    # Canonical sequence: Player X wins horizontally
    # Move positions: (row, col) 
    moves = [
        (7, 6),  # X
        (7, 7),  # O  
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins by completing horizontal line of 5
    ]
    
    # Play the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()