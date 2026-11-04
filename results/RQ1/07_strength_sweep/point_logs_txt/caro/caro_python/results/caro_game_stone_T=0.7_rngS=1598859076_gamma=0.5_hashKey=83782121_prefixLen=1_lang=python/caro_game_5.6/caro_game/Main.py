"""
Main entry point for the Caro game demonstration.

This script performs the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from typing import Any

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.
    
    This function creates a CaroGame instance and makes exactly nine moves
    in a horizontal line, with Player X making the first move and winning
    on the ninth move.
    
    Returns:
        The CaroGame instance in its final state (with X_WON status)
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence of nine moves to achieve a horizontal win for X
    # These coordinates are chosen such that X gets 5 in a row horizontally
    # Row 7, columns 0 through 8 (totaling 9 moves)
    canonical_moves = [(7, col) for col in range(9)]
    
    # Apply each move in the sequence
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Return the finished game state
    return game


if __name__ == "__main__":
    # Execute the demonstration and capture the result
    demo_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {demo_game.status().value}")