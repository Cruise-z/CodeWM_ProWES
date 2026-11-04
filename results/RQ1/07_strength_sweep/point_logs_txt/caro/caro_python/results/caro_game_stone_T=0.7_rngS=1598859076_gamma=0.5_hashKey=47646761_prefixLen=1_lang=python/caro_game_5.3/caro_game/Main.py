"""
Entry point for the Caro (Gomoku) game demonstration.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This function constructs a CaroGame with the default 15x15 board
    and first player X, then executes exactly nine moves that result
    in a horizontal win for X on the ninth move.
    
    After the sequence, it prints the final game status and exits.
    """
    # Construct game with default parameters
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Horizontal win for X (positions 0,0 through 0,4)
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()