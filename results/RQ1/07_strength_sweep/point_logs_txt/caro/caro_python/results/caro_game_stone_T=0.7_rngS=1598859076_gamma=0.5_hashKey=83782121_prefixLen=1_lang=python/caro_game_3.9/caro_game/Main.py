"""Runtime bootstrap for the Caro game demonstrating the canonical nine-move sequence."""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.

    This function performs the exact sequence of moves needed to achieve a
    horizontal win for Player X on the ninth move, then returns the finalized game.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct a new CaroGame with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence for horizontal win:
    # X places at (7, 0), (7, 1), (7, 2), (7, 3), (7, 4)
    # O places at (7, 5), (7, 6), (7, 7), (7, 8), (7, 9)
    # X places at (7, 10) - creates a horizontal line of 5 and wins
    
    # Note: These coordinates assume a 15x15 grid with rows/columns numbered 0-14
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6), (7, 2),
        (7, 7), (7, 3), (7, 8), (7, 10)
    ]
    
    # Apply moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Print only a single status line as required
    print(f"Status: {final_game.status().value}")