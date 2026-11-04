"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print the final result.
    
    This function follows the exact sequence described in the requirements:
    - Creates a CaroGame with default 15x15 board and X as the first player
    - Plays exactly nine moves in a horizontal line
    - Prints a single line with the final game status
    - Exits cleanly
    
    The sequence is hardcoded to ensure deterministic behavior:
    - Moves 1-8: Player X places stones in a horizontal line (0, 0) through (0, 7)
    - Move 9: Player X places stone at (0, 8) completing a five-in-a-row
    """
    # Create a new game instance
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Horizontal line of X stones: (0,0) through (0,8) - winning move at (0,8)
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status as required
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()