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
    
    This function follows the exact sequence described in the requirements:
    - Creates a CaroGame with default 15x15 board and Player.X as first player
    - Plays nine moves in a horizontal line for X, leading to an X win
    - Prints a single line with the final game status
    - Exits cleanly after execution
    """
    # Create a new game instance with default parameters
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    # These moves place stones horizontally for X, creating a winning line
    moves = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 4),  # X places at (7, 4)
        (7, 7),  # O places at (7, 7)
        (7, 3),  # X places at (7, 3)
        (7, 8),  # O places at (7, 8)
        (7, 2),  # X places at (7, 2)
        (7, 9),  # O places at (7, 9)
        (7, 1),  # X places at (7, 1) - completes five in a row
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status of the game
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()