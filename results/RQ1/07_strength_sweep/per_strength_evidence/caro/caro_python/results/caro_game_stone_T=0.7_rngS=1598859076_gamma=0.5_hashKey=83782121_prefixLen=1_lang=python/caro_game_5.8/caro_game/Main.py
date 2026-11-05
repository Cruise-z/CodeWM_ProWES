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
    # Initialize the game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence of nine moves resulting in X horizontal win
    # These coordinates represent positions on a 15x15 grid
    # The pattern forms a horizontal line, winning on the 9th move
    canonical_moves = [
        (7, 5),  # X move
        (7, 4),  # O move
        (7, 6),  # X move
        (7, 3),  # O move
        (7, 7),  # X move
        (7, 2),  # O move
        (7, 8),  # X move
        (7, 1),  # O move
        (7, 9),  # X move - this should result in a win for X
    ]
    
    # Apply all moves in sequence
    for row, col in canonical_moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demonstration game
    demo_game = run_demo()
    
    # Print final status once as required
    print(f"Status: {demo_game.status().value}")