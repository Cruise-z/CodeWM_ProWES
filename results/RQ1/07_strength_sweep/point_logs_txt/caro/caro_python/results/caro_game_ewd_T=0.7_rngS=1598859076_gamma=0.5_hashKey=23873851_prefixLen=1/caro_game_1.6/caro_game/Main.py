"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.

    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence
    # Moves are designed to create a horizontal line of 5 stones for X
    moves: List[tuple[int, int]] = [
        (7, 5),  # X first
        (8, 5),  # O second
        (7, 6),  # X third
        (8, 6),  # O fourth
        (7, 7),  # X fifth
        (8, 7),  # O sixth
        (7, 8),  # X seventh
        (8, 8),  # O eighth
        (7, 9),  # X ninth - creates horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")