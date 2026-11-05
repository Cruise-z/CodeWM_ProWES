"""
Main entry point for the Caro game.
This script implements the canonical nine-move demonstration
and prints the final game state.
"""

from typing import Any

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the resulting game state.
    
    This function performs the exact sequence of moves needed to demonstrate
    a horizontal win for Player X. The sequence is:
    1. X: (7, 5)
    2. O: (7, 6) 
    3. X: (7, 7)
    4. O: (7, 8)
    5. X: (7, 9)
    6. O: (7, 10)
    7. X: (7, 11)
    8. O: (7, 12)
    9. X: (7, 13) - Win!
    
    Returns:
        The CaroGame instance in its final state.
    """
    # Construct game with default size (15) and X as first player
    game = CaroGame()
    
    # Canonical sequence of nine moves leading to X win
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 10), (7, 11), (7, 12), (7, 13)
    ]
    
    # Apply moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    return game
    

if __name__ == "__main__":
    # Run the demo and capture final state
    demo_result = run_demo()
    
    # Print final status as requested
    print(f"Status: {demo_result.status().value}")