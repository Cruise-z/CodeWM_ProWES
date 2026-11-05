"""Demonstration of the Caro game using the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X as the first player,
then performs the exactly nine canonical moves to result in an X win,
printing the status once and exiting.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo and print final status."""
    # Create the game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the exactly nine canonical moves
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8),
        (7, 4), (7, 9), (7, 3), (7, 10),
        (7, 2)  # Ninth move completes horizontal win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the status once at the end
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()