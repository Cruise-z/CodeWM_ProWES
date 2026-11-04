"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements.
The program initializes a CaroGame, executes the nine moves, prints the final
status once, then exits deterministically.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move demo sequence and print the final result.
    
    This function follows these steps:
    1. Constructs a CaroGame with default size (15) and X as the first player
    2. Plays exactly nine moves that result in a horizontal win for X
    3. Prints a single line showing the final game status
    4. Exits cleanly with no additional output
    """
    # Initialize the game with default parameters (15x15 board, X starts)
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # These moves create a horizontal line of 5 X's in the 6th row (index 5)
    moves = [
        (5, 0), (4, 0), (5, 1), (4, 1), (5, 2),
        (4, 2), (5, 3), (4, 3), (5, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status of the game as a single line
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()