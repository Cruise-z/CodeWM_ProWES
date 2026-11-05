"""Demonstration of the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X starting first.
It then executes a predetermined nine-move sequence known to result in
an X win on the ninth move. The status is printed once and the program exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create the game with the default 15x15 board and X as the first player
    game = CaroGame()
    
    # Define the sequence of moves leading to an X win
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2)   # Player X - should result in win
    ]
    
    # Execute move sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final state
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()