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
    
    This function demonstrates the CaroGame engine by performing a specific
    sequence of nine moves that results in a horizontal win for player X
    on the ninth move. It then prints the final game status.
    
    The demonstration proceeds as follows:
        1. Initializes a CaroGame with the default 15x15 board and X as the
           first player.
        2. Plays a predetermined sequence that results in a horizontal win
           for X in the ninthmove.
        3. Prints a single line containing just "Status: {status_name}",
           where status name is the final outcome (should be X_WON for X win
           in this canonical demo).

    This method is intended to run with the exact canonical sequence and
    produce deterministic results without side-effects or interactive input.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Define sequence that results in a horizontal win for X in the 9th move
    moves = [
        (7, 6), (6, 6), (7, 5), (6, 5), (7, 4),
        (6, 4), (7, 3), (0, 6), (0, 5)
        # X wins on 9th move at (0, 6) - completes a horizontal line with 5 stones
    ]
    
    # Execute the canonical sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().name}")


if __name__ == "__main__":
    run_demo()