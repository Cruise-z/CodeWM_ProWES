"""Demonstration of the Caro game with the canonical nine-move sequence.

This module executes a predetermined sequence of moves to
demonstrate gameplay and win condition detection.
"""

from caro import CaroGame, Player


def run_demo() -> None:
    """Run the canonical nine-move demo that leads to an X win."""
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Execute the precise nine-move sequence:
    # Moves 1-4: X places horizontally
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9),  # Horizontal sequence for X
        (7, 5),                          # Block O's attempt
        (7, 4), (7, 3), (7, 2), (7, 1)   # Additional moves for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print final state
    print(f"Status: {game.status().value}")


if __name__ == "__main__":
    run_demo()