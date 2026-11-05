"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from .caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal X win pattern
    # Sequence of moves that results in X winning horizontally on the 9th move
    canonical_moves: List[tuple[int, int]] = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in canonical_moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo and get final game state
    final_game = run_demo()
    
    # Print single status line and exit
    print(f"Status: {final_game.status().value}")