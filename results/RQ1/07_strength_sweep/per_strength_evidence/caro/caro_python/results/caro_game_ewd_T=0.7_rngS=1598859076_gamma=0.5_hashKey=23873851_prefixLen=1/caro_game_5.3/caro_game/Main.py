"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Create a new game with default settings (15x15 board, X starts first)
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move horizontal X win sequence
    # These positions represent a horizontal line of X pieces
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first
        (7, 2),  # O second
        (7, 4),  # X third
        (7, 1),  # O fourth
        (7, 5),  # X fifth
        (7, 0),  # O sixth
        (7, 6),  # X sixth
        (7, 7),  # O seventh
        (7, 8),  # X eighth - this should result in a win
    ]

    # Execute each move
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print only a single status line
    print(f"Status: {final_game.status().value}")