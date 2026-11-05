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
    and X starting, then executes precisely the nine canonical
    moves that result in an horizontal win for X, printing just
    a single line indicating the final outcome.
    
    Examples:
        >>> run_demo()  # Executes and exits
    """
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 6), (7, 5), (7, 4), (7, 3), (7, 2),
        (7, 9), (7, 10), (7, 11), (7, 12)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().name}")


if__name__ == "__main__":
    run_demo()