"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win pattern for X
    # Position: (row, col)
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first move
        (7, 4),  # O first move
        (7, 2),  # X second move
        (7, 5),  # O second move
        (7, 1),  # X third move
        (7, 6),  # O third move
        (7, 0),  # X fourth move
        (7, 7),  # O fourth move
        (7, 8),  # X fifth move - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute canonical demo
    final_game = run_demo()
    
    # Print single status line and exit
    print(f"Status: {final_game.status().value}")