"""
Main entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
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
    9. X at (7, 8) - wins
    
    Returns:
        The CaroGame instance in its final state.
    """
    # Construct game with default size (15) and X starting
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move sequence
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demonstration and print the result
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")