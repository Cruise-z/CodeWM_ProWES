"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Run the canonical nine-move demo sequence.
    
    This function executes the exact sequence of moves that will lead
    to a horizontal win for player X on the ninth move, then prints
    the final game status.
    """
    # Create a new game with default size (15x15) and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These moves form a horizontal line for X, winning on the 9th move
    moves = [
        (7, 5),  # X places stone at (7, 5)
        (6, 5),  # O places stone at (6, 5)
        (7, 6),  # X places stone at (7, 6)
        (6, 6),  # O places stone at (6, 6)
        (7, 7),  # X places stone at (7, 7)
        (6, 7),  # O places stone at (6, 7)
        (7, 8),  # X places stone at (7, 8)
        (6, 8),  # O places stone at (6, 8)
        (7, 9),  # X places stone at (7, 9) - wins!
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()