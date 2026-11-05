"""Demonstration script for the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame and executes the predefined canonical
nine-move sequence to result in an X win. It then prints the final game
status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo and print final result."""
    # Create a new game with default 15x15 board and X as starting player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (7, 10)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()