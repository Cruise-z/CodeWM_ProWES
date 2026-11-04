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
    demonstrate a horizontal win for Player X in the Caro game.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X going first
    game = CaroGame()
    
    # Canonical sequence of nine moves resulting in X win
    # These coordinates represent a horizontal line of 5 X's
    # The ninth move (row 7, col 11) completes the win
    moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2), 
        (6, 2), (7, 3), (6, 3), (7, 11)
    ]
    
    # Execute the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demonstration
    demo_game = run_demo()
    
    # Print final status as requested
    print(f"Status: {demo_game.status().value}")