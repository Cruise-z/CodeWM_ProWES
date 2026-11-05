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
    # This sequence places five X's in a row horizontally on the first row
    moves: List[tuple[int, int]] = [
        (0, 0),  # X first move
        (1, 0),  # O first move
        (0, 1),  # X second move
        (1, 1),  # O second move
        (0, 2),  # X third move
        (1, 2),  # O third move
        (0, 3),  # X fourth move
        (1, 3),  # O fourth move
        (0, 4),  # X fifth move - wins game
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final state is X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    return game


if __name__ == "__main__":
    # Execute the demo and get result
    final_game = run_demo()
    
    # Print only a status summary line
    print(f"Status: {final_game.status().value}")