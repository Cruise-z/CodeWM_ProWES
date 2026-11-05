"""Entry point for the Caro game demonstrating the canonical nine-move sequence.

This module constructs a CaroGame with a 15x15 board and X as the first player,
then performs the exact nine-move sequence to result in an X win. The outcome
is then printed as a single status line and the program exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo sequence and print final result."""
    # Create the game with default 15x15 board and X as the first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the nine canonical moves to get an X win on move 9
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (3, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the status once
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()