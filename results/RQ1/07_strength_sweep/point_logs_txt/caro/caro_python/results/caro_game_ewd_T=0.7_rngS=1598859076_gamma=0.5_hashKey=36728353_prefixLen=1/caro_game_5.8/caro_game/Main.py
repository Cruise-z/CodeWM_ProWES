"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status
and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Create a new game with the standard 15x15 board and X starting
    game = CaroGame(size=15, first_player=Player.X)

    # Execute the exact nine canonical moves to get a horizontal win for X
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - should win horizontally here
    ]

    for row, col in moves:
        game.move(row, col)

    # Print the final status of the game
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()