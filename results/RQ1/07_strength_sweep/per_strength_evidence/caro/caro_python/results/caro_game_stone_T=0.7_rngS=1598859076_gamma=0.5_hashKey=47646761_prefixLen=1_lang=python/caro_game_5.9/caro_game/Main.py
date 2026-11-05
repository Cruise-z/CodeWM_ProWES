"""
Entry point for the Caro game demonstration.

This module demonstrates the canonical nine-move sequence that results in
an X win on a 15x15 board, printing the final game status once and exiting.
"""

from caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move demo sequence.
    
    This function follows the exact sequence needed to achieve a horizontal
    win for X in the canonical starting configuration. It prints the final
    game status and exits.
    """
    # Create a new game with the canonical 15x15 board and X starting first
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # These coordinates are chosen to create a horizontal line of 5 X's
    moves = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 4),  # X places at (7, 4)
        (7, 7),  # O places at (7, 7)
        (7, 3),  # X places at (7, 3)
        (7, 8),  # O places at (7, 8)
        (7, 2),  # X places at (7, 2)
        (7, 9),  # O places at (7, 9)
        (7, 1),  # X places at (7, 1) - creates winning horizontal line
    ]
    
    # Apply each move in the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final game status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()