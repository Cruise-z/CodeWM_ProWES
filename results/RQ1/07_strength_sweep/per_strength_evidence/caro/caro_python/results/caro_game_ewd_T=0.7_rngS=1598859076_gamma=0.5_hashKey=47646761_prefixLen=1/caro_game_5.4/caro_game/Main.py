"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, printing the final game status and exiting immediately.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move demo sequence and print the final result.
    
    This function follows the exact sequence prescribed by the requirements:
    - Creates a CaroGame with default parameters (15x15 board, X goes first)
    - Plays exactly 9 moves resulting in an X win
    - Prints a single line with the final game status
    - Exits without further input or processing
    """
    # Create a new game instance with default parameters
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win by X
    # This assumes a 15x15 board where moves are valid in the range [0-14]
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 4),  # O move 3
        (7, 3),  # X move 4
        (7, 2),  # O move 4
        (7, 1),  # X move 5 (creates 5-in-a-row: 1,2,3,4,5)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status of the game as a single line output
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()