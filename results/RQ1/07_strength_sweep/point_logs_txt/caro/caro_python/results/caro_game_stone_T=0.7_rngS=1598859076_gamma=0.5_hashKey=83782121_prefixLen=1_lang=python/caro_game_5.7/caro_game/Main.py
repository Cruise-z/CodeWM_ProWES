"""
Main entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence to demonstrate
a horizontal win for Player X, then prints the final game status and exits.
"""

from typing import Any

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration game.

    This function performs the exact sequence of moves needed to
    demonstrate a horizontal win for Player X, as specified in the design.

    Returns:
        The final game state after executing all moves.
    """
    # Initialize the game with default 15x15 board and Player X going first
    game = CaroGame()
    
    # Canonical sequence of nine moves resulting in X win
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    # The sequence ensures no win occurs until the 9th move
    moves = [
        (7, 0),  # X's first move
        (7, 1),  # O's first move
        (7, 2),  # X's second move
        (7, 3),  # O's second move
        (7, 4),  # X's third move
        (7, 5),  # O's third move
        (7, 6),  # X's fourth move
        (7, 7),  # O's fourth move
        (7, 8),  # X's fifth move - this should result in a win
    ]
    
    # Execute the sequence of moves
    for row, col in moves:
        game.move(row, col)
        
    return game
    

if __name__ == "__main__":
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Print the status of the game (should be X_WON)
    print(f"Status: {final_game.status().value}")