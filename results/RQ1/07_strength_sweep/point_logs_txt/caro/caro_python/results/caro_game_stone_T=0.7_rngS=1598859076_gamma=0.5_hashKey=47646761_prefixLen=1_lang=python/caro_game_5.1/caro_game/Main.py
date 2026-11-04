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
    - Move 9: Player X places stone (0, 8) completing a horizontal line of 9 stones
    """
    # Create a new game instance
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Horizontal sequence: X places stones in row 0, columns 0-8
    for col in range(9):
        game.move(0, col)
    
    # Print the final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()