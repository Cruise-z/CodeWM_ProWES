"""
Entry point for the Caro (Gomoku) game demonstration.

This script executes the canonical nine-move sequence that results in
an X win, then prints the final game status and exits.
"""

from caro import CaroGame, Player, Status


def run_demo():
    """
    Execute the canonical nine-move sequence and print the final result.
    
    This function demonstrates the expected behavior of the CaroGame
    by performing the exact sequence that leads to an X win, then
    prints 'Status: X_WON' and exits.
    """
    # Create a new game with the default 15x15 board and X as the first player
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # This creates a horizontal line of 5 X's in the top row
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4)   # X places at (0, 4) - completes 5 in a row, X wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()