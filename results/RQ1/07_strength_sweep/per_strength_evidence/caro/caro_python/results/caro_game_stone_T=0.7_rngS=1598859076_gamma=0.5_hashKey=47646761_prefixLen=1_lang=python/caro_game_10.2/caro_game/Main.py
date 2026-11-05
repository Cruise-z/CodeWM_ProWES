"""
Runtime bootstrap executing the canonical nine-move demo and printing once.

This module provides the entry point for running the canonical CaroGame
demo, executing exactly nine moves to achieve a horizontal win for X,
printing the final game status, and then exiting.
"""

from.caro import CaroGame, Player


def run_demo():
    """
    Execute the canonical nine-move sequence and print game status.
    
    This function demonstrates the CaroGame engine by performing a
    predetermined sequence of nine moves that results in a horizontal
    win for player X. After the final move, it prints 'Status: X_WON'
    and exits.
    
    Examples:
        >>> run_demo()  # Executes and outputs 'Status: X_WON'
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6), (7, 7),
        (6, 7), (7, 8), (6, 8), (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()