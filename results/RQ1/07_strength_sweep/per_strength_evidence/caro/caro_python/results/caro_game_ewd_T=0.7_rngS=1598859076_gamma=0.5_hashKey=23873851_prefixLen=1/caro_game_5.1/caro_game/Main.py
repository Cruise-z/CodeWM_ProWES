"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The game instance in its terminal state after nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move horizontal win pattern:
    # X: (7,3), (7,4), (7,5), (7,6), (7,7) - five in a row horizontally
    # O: (7,2), (7,8), (6,4), (8,4), (5,4) - attempts to block or set up
    # The ninth move (7,7) should secure the win for X
    
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first
        (7, 2),  # O
        (7, 4),  # X second
        (7, 8),  # O
        (7, 5),  # X third
        (6, 4),  # O
        (7, 6),  # X fourth
        (8, 4),  # O
        (7, 7),  # X fifth - should result in a win
    ]

    # Execute each move
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    # Print final game status once
    print(f"Status: {final_game.status().value}")