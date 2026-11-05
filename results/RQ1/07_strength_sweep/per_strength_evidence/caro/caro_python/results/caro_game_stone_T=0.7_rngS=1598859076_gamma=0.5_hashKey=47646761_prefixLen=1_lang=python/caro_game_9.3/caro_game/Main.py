"""
Entry point for running the canonical CaroGame demonstration.

This script executes the exact sequence of nine moves that results in
an X win, then prints the final game status and exits.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence to demonstrate a horizontal win.
    
    This method performs the following actions:
        1. Constructs a CaroGame with the default 15x15 board and X as the first player
        2. Plays exactly 9 moves in a horizontal line, with X starting at (0, 0)
        3. Prints a single line containing 'Status: {final status}'
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()