"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entry point for the Caro game demonstration.
It constructs a CaroGame with default parameters, executes exactly nine
canonical moves, and then prints the final game status before exiting.
"""

from caro import CaroGame, Player


def main() -> None:
    """Execute the canonical nine-move sequence and print game status."""
    # Initialize game with default 15x15 board and Player.X starting
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    # This sequence will result in a horizontal win for Player.X
    canonical_moves = [
        (7, 4), (8, 4), (7, 3), (8, 3), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Print the final status once and exit
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    main()