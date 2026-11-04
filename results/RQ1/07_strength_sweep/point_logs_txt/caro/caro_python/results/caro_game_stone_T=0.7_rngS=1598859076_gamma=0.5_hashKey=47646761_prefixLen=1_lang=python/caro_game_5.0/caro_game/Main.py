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
    # Create a new game with default size (15) and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win
    moves = [
        (7, 5),  # X places at row 7, column 5
        (7, 6),  # O places at row 7, column 6
        (7, 4),  # X places at row 7, column 4
        (7, 7),  # O places at row 7, column 7
        (7, 3),  # X places at row 7, column 3
        (7, 8),  # O places at row 7, column 8
        (7, 2),  # X places at row 7, column 2
        (7, 9),  # O places at row 7, column 9
        (7, 1),  # X places at row 7, column 1 (WINNING MOVE)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()