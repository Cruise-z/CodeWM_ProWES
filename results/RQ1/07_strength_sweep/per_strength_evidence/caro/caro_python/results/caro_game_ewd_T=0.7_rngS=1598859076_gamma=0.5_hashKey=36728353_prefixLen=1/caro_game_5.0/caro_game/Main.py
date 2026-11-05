"""Entry point for the Caro game demo.

Executes the canonical nine-move sequence to demonstrate a horizontal win
for Player X, then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Initialize game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)

    # Execute the exact nine-move sequence:
    # Moves 1-8: X places stones horizontally to set up a potential five-in-a-row
    # Move 9: X wins by completing a horizontal line of five
    moves = [
        (7, 5),  # X places at row 7, col 5
        (7, 4),  # O places at row 7, col 4 (counterplay)
        (7, 6),  # X places at row 7, col 6
        (7, 3),  # O places at row 7, col 3
        (7, 7),  # X places at row 7, col 7
        (7, 2),  # O places at row 7, col 2
        (7, 8),  # X places at row 7, col 8
        (7, 1),  # O places at row 7, col 1
        (7, 9),  # X places at row 7, col 9 -> wins!
    ]

    for row, col in moves:
        game.move(row, col)

    # Print the status once
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()