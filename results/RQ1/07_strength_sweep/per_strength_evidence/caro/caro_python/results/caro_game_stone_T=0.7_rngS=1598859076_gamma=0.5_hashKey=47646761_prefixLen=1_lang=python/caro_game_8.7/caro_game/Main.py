"""
Entry point for running the canonical CaroGame demonstration.

This script executes the exact sequence of nine moves that results in
an X win, then prints the final game status and exits.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print game status.
    
    This demo:
    1. Constructs a CaroGame with default 15x15 board and X starting
    2. Plays exactly 9 moves in a horizontal line for X to win
    3. Prints a single line indicating the final outcome
    4. Exits deterministically
    
    Examples:
        >>> run_demo()
        Status: X_WON
    """
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # X places 5 stones in a horizontal line to win
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),
        (6, 5), (6, 6), (6, 7), (6, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()