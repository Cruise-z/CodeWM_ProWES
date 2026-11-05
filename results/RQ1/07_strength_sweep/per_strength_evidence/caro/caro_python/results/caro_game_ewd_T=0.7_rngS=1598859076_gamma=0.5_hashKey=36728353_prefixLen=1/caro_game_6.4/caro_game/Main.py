"""Demonstration script for the Caro game implementing the canonical nine-move sequence.

This module constructs a CaroGame instance and executes the exact nine-move
canonical sequence to achieve a horizontal X win on the ninth move. The
program outputs a single status line and exits deterministically.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Construct game with default 15x15 board and X starting
    game = CaroGame(size=15, first_player=Player.X)

    # Execute the exact nine-move canonical sequence:
    # Moves 1-8: X places stones horizontally in first row (0)
    # Move 9: X wins by placing at (0, 8) forming five in a row
    moves = [
        (0, 0),  # Player X
        (0, 1),  # Player O
        (0, 2),  # Player X
        (0, 3),  # Player O
        (0, 4),  # Player X
        (0, 5),  # Player O
        (0, 6),  # Player X
        (0, 7),  # Player O
        (0, 8),  # Player X - WINNING MOVE (Horizontal)
    ]

    for row, col in moves:
        game.move(row, col)

    # Print final result
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()