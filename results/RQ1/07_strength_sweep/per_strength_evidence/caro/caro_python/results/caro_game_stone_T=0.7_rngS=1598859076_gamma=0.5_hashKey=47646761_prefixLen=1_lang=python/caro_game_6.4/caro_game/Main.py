"""
Entry point for the Caro (Gomoku) game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win, following the exact sequence specified in the requirements.
"""

from caro import CaroGame, Player, Status


def run_demo():
    """
    Execute the canonical nine-move sequence and print the final result.
    
    This function follows these steps:
    1. Create a CaroGame with the default 15x15 board and Player.X as the first player
    2. Execute exactly nine moves forming a horizontal line for X
    3. Print the final game status
    4. Exit cleanly
    
    The moves are:
    - X places at (0, 0) - (0, 4) - five in a horizontal line
    - O places at (0, 5) - (0, 6) - two in a horizontal line  
    - X places at (0, 7) - (0, 9) - four in a horizontal line (total 5 after 9th move)
    
    This will trigger a horizontal win for X (the 9th move).
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0),  # X first
        (0, 5),  # O second
        (0, 1),  # X second
        (0, 6),  # O third
        (0, 2),  # X third
        (0, 7),  # O fourth
        (0, 3),  # X fourth
        (0, 8),  # O fifth
        (0, 4)   # X fifth - completes the win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()