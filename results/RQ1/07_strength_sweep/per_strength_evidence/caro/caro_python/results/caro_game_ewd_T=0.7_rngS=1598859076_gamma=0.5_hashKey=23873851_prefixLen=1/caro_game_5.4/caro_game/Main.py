"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The game instance in its terminal state after nine moves.
    """
    # Initialize game with default settings (15x15, X starts)
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal winning sequence
    # Each move places an X stone in a row to build a line of 5
    moves: List[tuple[int, int]] = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), 
                                   (7, 2), (7, 1), (7, 0), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute the demo sequence
    final_game = run_demo()
    
    # Print single status line and exit as required
    print(f"Status: {final_game.status().value}")