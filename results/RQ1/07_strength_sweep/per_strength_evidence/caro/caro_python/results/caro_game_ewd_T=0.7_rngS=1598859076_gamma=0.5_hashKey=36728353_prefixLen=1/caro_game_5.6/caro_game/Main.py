"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
for Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Construct game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)

    # Execute the exact nine canonical moves
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Win!
    ]

    for row, col in moves:
        game.move(row, col)

    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()