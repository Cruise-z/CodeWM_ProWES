"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X. It constructs a CaroGame instance,
executes the predefined moves, and prints the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move sequence and print the final result.
    
    This function follows the exact sequence needed to demonstrate a
    horizontal win for player X in the Caro game. It performs the following:
    1. Creates a CaroGame with the default 15x15 board and X as the first player
    2. Makes exactly nine moves in a horizontal line
    3. Prints a single line showing the final game status
    
    The game will end with X_WON status after the ninth move because
    player X places five stones in a horizontal line.
    """
    # Create a new CaroGame instance with default parameters
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    moves = [
        (7, 5),  # X places stone
        (7, 6),  # O places stone
        (7, 4),  # X places stone
        (7, 7),  # O places stone
        (7, 3),  # X places stone
        (7, 8),  # O places stone
        (7, 2),  # X places stone
        (7, 9),  # O places stone
        (7, 1),  # X places stone (creates five-in-a-row)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()