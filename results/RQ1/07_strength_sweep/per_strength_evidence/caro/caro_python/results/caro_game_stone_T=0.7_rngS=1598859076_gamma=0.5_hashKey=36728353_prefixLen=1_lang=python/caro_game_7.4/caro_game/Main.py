"""Demonstration script for the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and first player 'X',
executes the exactly nine canonical moves to result in an X win,
then prints the final game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence and print final result."""
    # Create a game with default 15x15 board and X as the starting player
    game = CaroGame(first_player=Player.X)
    
    # Execute the nine canonical moves to trigger a horizontal win for X
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 6), (5, 6), (4, 6), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the status once as required
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()