"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after executing the demo sequence.
    """
    # Create a new game with default settings (15x15 board, X starts first)
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence
    # These coordinates form a horizontal line of 5 stones for X
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first
        (8, 3),  # O
        (7, 4),  # X second
        (8, 4),  # O
        (7, 5),  # X third
        (8, 5),  # O
        (7, 6),  # X fourth
        (8, 6),  # O
        (7, 7),  # X fifth - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print only a single status line as required
    print(f"Status: {final_game.status().value}")