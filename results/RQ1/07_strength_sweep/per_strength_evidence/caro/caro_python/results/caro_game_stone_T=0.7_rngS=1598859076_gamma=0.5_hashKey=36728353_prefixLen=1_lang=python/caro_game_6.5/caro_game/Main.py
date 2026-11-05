"""Demonstration script for the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame and executes the exact nine-move
canonical sequence to trigger a horizontal win for Player X,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo and print final result."""
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These moves form a horizontal winning line for X
    moves = [
        (7, 6),  # X plays first
        (7, 7),  # O responds
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),
        (7, 3),  # X plays to form 5 in a horizontal line
        (7, 10),
        (7, 2),  # Final move completes horizontal win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()