"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from .caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal winning sequence for X
    # Position: (row, col)
    moves: List[tuple[int, int]] = [
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
        (7, 4),  # X plays at (7, 4)
        (8, 4),  # O plays at (8, 4)
        (7, 5),  # X plays at (7, 5)
        (8, 5),  # O plays at (8, 5)
        (7, 6),  # X plays at (7, 6)
        (8, 6),  # O plays at (8, 6)
        (7, 7),  # X plays at (7, 7) - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")