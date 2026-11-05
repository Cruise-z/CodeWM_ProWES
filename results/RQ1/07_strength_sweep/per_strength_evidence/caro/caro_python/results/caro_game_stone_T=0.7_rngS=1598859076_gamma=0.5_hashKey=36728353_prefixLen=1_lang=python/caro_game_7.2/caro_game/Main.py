"""Demonstration of the Caro game with the canonical nine-move winning sequence.

This module constructs a CaroGame and executes the predefined canonical
nine-move sequence to result in an X win. It then prints the final game
status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo leading to an X win."""
    # Create a new Caro game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine moves for a horizontal X win
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8),
        (7, 9)  # Ninth move completes horizontal win for X
    ]
    
    # Execute the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()