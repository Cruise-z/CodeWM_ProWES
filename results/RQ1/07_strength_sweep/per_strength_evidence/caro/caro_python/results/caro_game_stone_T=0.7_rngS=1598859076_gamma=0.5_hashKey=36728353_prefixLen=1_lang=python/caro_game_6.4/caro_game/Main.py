"""Runtime bootstrap for the Caro game demonstrating the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X as the first player,
then performs the exactly nine canonical moves to result in an X win. The
program outputs a single line with the final game status before exiting.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence."""
    # Create the game with default 15x15 board and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the nine canonical moves leading to an X win
    moves = [
        (7, 7),  # Center start for simplicity
        (7, 8),
        (7, 6),
        (7, 9),
        (7, 5),
        (7, 10),
        (7, 4),
        (7, 11),
        (7, 3)   # Ninth move completes horizontal win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()