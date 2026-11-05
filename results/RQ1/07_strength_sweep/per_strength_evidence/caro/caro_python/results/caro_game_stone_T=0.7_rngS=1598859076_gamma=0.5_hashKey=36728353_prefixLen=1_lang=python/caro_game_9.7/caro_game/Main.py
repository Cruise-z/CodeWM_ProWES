"""Canonical demo entrypoint for Caro game.

Executes the exact nine-move sequence to trigger a horizontal win
for Player X, demonstrating core game logic in a deterministic fashion.
Afterwards, it outputs the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Create a game with the default 15x15 board and X starting first
    game = CaroGame()
    
    # Execute the precise nine canonical moves for a horizontal win
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - should win horizontally
    ]

    for row, col in moves:
        game.move(row, col)

    # Print the single final outcome line
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()