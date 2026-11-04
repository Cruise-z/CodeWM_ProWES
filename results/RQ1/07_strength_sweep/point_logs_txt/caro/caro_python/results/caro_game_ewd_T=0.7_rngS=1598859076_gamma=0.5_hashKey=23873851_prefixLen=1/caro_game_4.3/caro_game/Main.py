"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player


# Canonical nine-move horizontal win sequence
CANONICAL_MOVES: Final[list[tuple[int, int]]] = [
    (7, 3),  # X first
    (7, 4),  # O
    (7, 5),  # X
    (7, 6),  # O
    (7, 7),  # X
    (7, 8),  # O
    (7, 9),  # X
    (7, 10), # O
    (7, 11), # X - should win
]


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win scenario.

    Returns:
        The game instance in its final state after the demo completes.
    """
    # Initialize game with default settings (15x15, X starts)
    game = CaroGame(first_player=Player.X)

    # Execute canonical moves
    for row, col in CANONICAL_MOVES:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print single status line and exit as required
    print(f"Status: {final_game.status().value}")