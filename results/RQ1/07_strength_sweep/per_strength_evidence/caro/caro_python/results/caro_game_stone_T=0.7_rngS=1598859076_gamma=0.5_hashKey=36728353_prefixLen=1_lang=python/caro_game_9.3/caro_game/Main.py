"""Demonstration of the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame instance, executes a predetermined sequence
of nine moves leading to an X win, and outputs the resulting game status.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence and print final result."""
    # Create a game with the default 15x15 board and X as the starting player
    game = CaroGame(first_player=Player.X)
    
    # Define the nine canonical moves for a horizontal X win
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2)   # Player X - should win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final state
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()