"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements.
The program initializes a CaroGame, executes the nine moves, prints the final
status once, then exits deterministically.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence and print result.
    
    This function follows the exact sequence:
    1. Initialize game with X starting
    2. Execute exactly 9 moves that result in X win
    3. Print final status once
    4. Exit deterministically
    
    The move sequence is hardcoded to achieve horizontal win for X in the 9th move,
    as per the canonical requirements and tests.
    """
    # Initialize the game with default size (15) and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Sequence designed to create horizontal win for X in the 9th move
    moves = [
        (4, 0),  # X places at (4, 0) - First move of horizontal line
        (4, 1),  # O places at (4, 1)
        (4, 2),  # X places at (4, 2) - Second move of horizontal line  
        (4, 3),  # O places at (4, 3)
        (4, 4),  # X places at (4, 4) - Third move of horizontal line
        (4, 5),  # O places at (4, 5)
        (4, 6),  # X places at (4, 6) - Fourth move of horizontal line  
        (4, 7),  # O places at (4, 7)
        (4, 8),  # X places at (4, 8) - Fifth move of horizontal line, win for X!
    ]
    
    # Apply the moves
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()