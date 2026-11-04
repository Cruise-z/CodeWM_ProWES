"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo.
    """
    # Initialize game with default 15x15 board and X going first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal X win sequence
    # Position: (7, 0) through (7, 8) for player X
    moves: List[tuple[int, int]] = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo and get final game state
    final_game = run_demo()
    
    # Print single status line and exit
    print(f"Status: {final_game.status().value}")