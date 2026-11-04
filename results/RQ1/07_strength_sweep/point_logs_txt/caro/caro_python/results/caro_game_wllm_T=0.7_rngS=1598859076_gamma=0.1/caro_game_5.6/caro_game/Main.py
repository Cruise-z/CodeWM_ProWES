"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import NoReturn

from .caro import CaroGame, Player


def main() -> None:
    """Execute the canonical nine-move sequence and print the final status."""
    # Construct a CaroGame with default size 15 and first player X
    game = CaroGame(first_player=Player.X)

    # Execute the exact canonical nine-move sequence
    # Moves designed to create a horizontal win for X on the ninth move
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - Should result in a horizontal win
    ]

    for row, col in moves:
        game.move(row, col)

    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()