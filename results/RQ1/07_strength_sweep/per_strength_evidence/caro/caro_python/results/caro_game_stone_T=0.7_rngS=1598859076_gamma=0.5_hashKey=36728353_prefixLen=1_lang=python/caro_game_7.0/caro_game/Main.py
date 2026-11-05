"""Demonstration of the Caro game with the canonical nine-move winning sequence.

This module executes a predetermined series of moves to demonstrate
a horizontal win for Player X in the Caro game. The sequence is
designed such that no victory occurs until the ninth move, ensuring
that the win condition is checked and properly declared.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Execute the canonical nine-move demo that leads to an X win."""
    # Create a new Caro game with the standard 15x15 board
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the fixed nine-move sequence to trigger a horizontal win for X
    moves = [
        (7, 5), (6, 5), (7, 6),
        (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9)
    ]
    
    # Apply each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Print the resulting game status
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()