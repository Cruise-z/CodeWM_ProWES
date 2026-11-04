"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.

    Returns:
        The final game state after the demo completes.
    """
    # Create a new game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # These coordinates form a horizontal line of 5 stones for X starting at row 7, col 0
    moves: List[tuple[int, int]] = [
        (7, 0),  # X move
        (6, 0),  # O move
        (7, 1),  # X move
        (6, 1),  # O move
        (7, 2),  # X move
        (6, 2),  # O move
        (7, 3),  # X move
        (6, 3),  # O move
        (7, 4),  # X move - wins game
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print single status line as required
    print(f"Status: {final_game.status().value}")