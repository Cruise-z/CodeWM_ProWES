"""
Entry point for running the canonical nine-move demo of the CaroGame.

This script executes a predetermined sequence of nine moves that results
in a horizontal win for player X. It then prints the final game status
and exits deterministically.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print result.
    
    This method constructs a CaroGame with the default 15x15 board
    and X as the starting player. It then makes exactly nine moves
    in a horizontal line, leading to an X win, and finally prints
    'Status: X_WON' and exits.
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