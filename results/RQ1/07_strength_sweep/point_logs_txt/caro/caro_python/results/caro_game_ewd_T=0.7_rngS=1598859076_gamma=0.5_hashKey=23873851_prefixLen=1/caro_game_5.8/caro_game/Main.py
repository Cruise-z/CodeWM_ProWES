"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario."""
    # Initialize game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal winning sequence for X
    # Position: (7, 0) to (7, 8) inclusive 
    winning_sequence: List[tuple[int, int]] = [(7, 0), (7, 2), (7, 1), (7, 4), (7, 3), 
                                               (7, 6), (7, 5), (7, 8), (7, 7)]
    
    for row, col in winning_sequence:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo sequence
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")