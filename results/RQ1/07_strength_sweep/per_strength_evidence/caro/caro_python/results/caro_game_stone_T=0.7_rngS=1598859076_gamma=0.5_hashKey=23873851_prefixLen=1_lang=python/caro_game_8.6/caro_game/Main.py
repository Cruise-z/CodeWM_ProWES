"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List
from .caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal winning sequence for player X
    # This sequence places five X pieces in a row horizontally
    winning_sequence: List[tuple[int, int]] = [
        (7, 2),  # X first
        (8, 2),  # O
        (7, 3),  # X second
        (8, 3),  # O
        (7, 4),  # X third
        (8, 4),  # O
        (7, 5),  # X fourth
        (8, 5),  # O
        (7, 6),  # X fifth - wins
    ]
    
    # Execute each move in sequence
    for row, col in winning_sequence:
        game.move(row, col)
        
    return game
    

if __name__ == "__main__":
    # Execute canonical demo and retrieve final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")