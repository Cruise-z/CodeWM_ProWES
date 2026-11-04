"""
Main entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status and exits.
"""

from typing import Any
from.caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.
    
    This function performs the exact sequence of moves needed to
    demonstrate a horizontal win for Player X. The sequence is:
    1. X at (7, 0) 
    2. O at (7, 1)
    3. X at (7, 2)
    4. O at (7, 3)
    5. X at (7, 4)
    6. O at (7, 5)
    7. X at (7, 6)
    8. O at (7, 7)
    9. X at (7, 8) - completes horizontal line of 5
    
    Returns:
        The CaroGame instance in its final state (X_WON status)
    """
    # Initialize game with default 15x15 board and X going first
    game = CaroGame()
    
    # Canonical sequence of nine moves
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demonstration
    demo_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {demo_game.status().value}")