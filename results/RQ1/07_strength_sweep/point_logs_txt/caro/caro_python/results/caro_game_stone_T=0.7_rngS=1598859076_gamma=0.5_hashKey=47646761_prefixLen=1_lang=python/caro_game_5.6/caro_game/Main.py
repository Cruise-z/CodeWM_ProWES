"""
Entry point for the Caro (Five in a Row) game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, printing the final game status and exiting.
"""

from caro import CaroGame, Player, Status


def run_demo():
    """
    Execute the canonical nine-move sequence and print the final result.
    
    This function follows the exact sequence:
    1. Initialize a CaroGame with default 15x15 board and Player.X as first player
    2. Execute exactly nine moves in a horizontal line
    3. Print the final game status (should be X_WON)
    4. Exit cleanly
    
    This is a deterministic, headless operation with no external dependencies
    beyond the caro package.
    """
    # Construct game with default parameters
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # This creates a horizontal line of 5 X's in the first row
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()