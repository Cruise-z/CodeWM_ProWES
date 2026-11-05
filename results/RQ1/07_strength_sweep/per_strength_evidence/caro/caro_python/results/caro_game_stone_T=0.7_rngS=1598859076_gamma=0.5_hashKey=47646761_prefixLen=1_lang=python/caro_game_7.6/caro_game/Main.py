"""
Entry point for the Caro game demonstration.

This script executes the canonical nine-move sequence that results
in a horizontal win for player X, then prints the final game status
and exits.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This method constructs a CaroGame with the default 15x15 board
    and X starting first. It then executes exactly nine moves that
    form a winning horizontal line for X, prints the final result,
    and exits.
    
    The moves are:
        1. X: (7, 6)
        2. O: (7, 5)
        3. X: (7, 7)
        4. O: (7, 4)
        5. X: (7, 8)
        6. O: (7, 3)
        7. X: (7, 9)
        8. O: (7, 2)
        9. X: (7, 10) - wins
    
    This represents a canonical horizontal win for X.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Define the canonical nine-move sequence
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins
    ]
    
    # Execute the moves
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()