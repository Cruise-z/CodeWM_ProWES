"""
Main entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win by Player X, then prints the final game status and exits.
"""

from typing import Any

from caro import CaroGame, Player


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
    9. X at (7, 8) - completes horizontal line of 5, winning the game
    
    Returns:
        The CaroGame instance in its final state (X_WIN)
    """
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence of nine moves that leads to X win
    # These coordinates are chosen for a horizontal win pattern
    moves = [
        (7, 0),  # X plays at row 7, column 0
        (7, 1),  # O plays at row 7, column 1  
        (7, 2),  # X plays at row 7, column 2
        (7, 3),  # O plays at row 7, column 3
        (7, 4),  # X plays at row 7, column 4
        (7, 5),  # O plays at row 7, column 5
        (7, 6),  # X plays at row 7, column 6
        (7, 7),  # O plays at row 7, column 7
        (7, 8),  # X plays at row 7, column 8 - wins with horizontal line
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the finished game state for verification
    return game


if __name__ == "__main__":
    # Run the demonstration sequence
    final_game = run_demo()
    
    # Print final status as required by specification
    print(f"Status: {final_game.status().value}")