"""
Entry point for the Caro (Gomoku) game demonstration.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This function follows these steps:
    1. Constructs a CaroGame with default 15x15 board and X as first player
    2. Plays exactly nine moves in a horizontal line to achieve a win
    3. Prints a single line showing the final game status
    4. Exits cleanly
    
    The move sequence is hardcoded to ensure deterministic, reproducible behavior.
    """
    # Create a new game with default parameters
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    # This creates five stones in a horizontal line for player X
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # X places five stones in a row
        (6, 5), (6, 6), (6, 7), (6, 8)           # O places counter-stones
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()