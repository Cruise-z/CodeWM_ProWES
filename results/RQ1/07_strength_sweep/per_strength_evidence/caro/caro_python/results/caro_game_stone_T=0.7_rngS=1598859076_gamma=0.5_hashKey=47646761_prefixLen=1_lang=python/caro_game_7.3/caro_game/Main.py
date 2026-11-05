"""
Entry point for the Caro (Five in a Row) game demonstration.

This script executes the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print game status.
    
    This function demonstrates the expected behavior of the CaroGame
    by performing a specific series of moves that result in a win
    for player X in a horizontal line.
    """
    # Create a new game with the default 15x15 board and Player.X going first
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
        (7, 1),  # X places stone - completes a horizontal line of 5
    ]
    
    # Execute each move in the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()