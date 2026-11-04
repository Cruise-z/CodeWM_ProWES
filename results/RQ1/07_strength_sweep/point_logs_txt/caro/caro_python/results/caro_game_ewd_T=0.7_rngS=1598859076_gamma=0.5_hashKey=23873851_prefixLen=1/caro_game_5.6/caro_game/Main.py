"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The game instance in its terminal state after nine moves.
    """
    # Initialize game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move horizontal winning sequence for X
    # This sequence places X pieces horizontally at positions:
    # (7, 0) (7, 1) (7, 2) (7, 3) (7, 4) (7, 5) (7, 6) (7, 7) (7, 8)
    # The ninth move at (7, 8) should result in X winning
    moves: List[tuple[int, int]] = [
        (7, 0),  # X move
        (7, 2),  # O move
        (7, 1),  # X move
        (7, 3),  # O move
        (7, 2),  # X move
        (7, 4),  # O move
        (7, 3),  # X move
        (7, 5),  # O move
        (7, 4),  # X move (winning)
    ]

    # Execute moves in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    # Print final game status
    print(f"Status: {final_game.status().value}")