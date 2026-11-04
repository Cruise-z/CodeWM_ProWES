"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
by player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Construct game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)

    # Execute the exact nine canonical moves
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - Win move
    ]

    for row, col in moves:
        game.move(row, col)

    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()