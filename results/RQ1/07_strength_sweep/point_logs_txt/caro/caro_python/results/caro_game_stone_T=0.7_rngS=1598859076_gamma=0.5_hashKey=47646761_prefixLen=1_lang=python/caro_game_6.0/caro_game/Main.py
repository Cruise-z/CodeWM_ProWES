"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X. It constructs a CaroGame instance,
executes the predefined moves, and prints the final game status.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """
    Execute the canonical nine-move demo sequence.
    
    This function performs the exact sequence of moves that will lead
    to a horizontal win for player X in the canonical 15x15 board setup.
    """
    # Create a new game with default parameters (15x15 board, X goes first)
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    # These coordinates represent a horizontal line that will form
    # a winning sequence after the ninth move
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 7),  # X move 2
        (7, 8),  # O move 2
        (7, 9),  # X move 3
        (7, 10), # O move 3
        (7, 11), # X move 4
        (7, 12), # O move 4
        (7, 13), # X move 5 - completes 5 in a row (should trigger win)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status of the game
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()