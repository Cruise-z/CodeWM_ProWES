"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
by player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo sequence."""
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)

    # Execute the exact nine-move canonical sequence:
    # Moves 1-8: X plays horizontally in top row (0)
    # Move 9: X wins by completing a horizontal line of 5
    moves = [
        (0, 0),  # Player X
        (1, 0),  # Player O
        (0, 1),  # Player X
        (1, 1),  # Player O
        (0, 2),  # Player X
        (1, 2),  # Player O
        (0, 3),  # Player X
        (1, 3),  # Player O
        (0, 4),  # Player X - wins!
    ]

    for row, col in moves:
        game.move(row, col)

    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()