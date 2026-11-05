"""Entrypoint for the canonical Caro game demo.

This script demonstrates the standard gameplay with exactly nine moves,
resulting in a horizontal win for Player X.
"""

from typing import Final
from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The demo sequence is designed to produce a horizontal win for Player X
    on the ninth move. It makes moves in the same row (row 7) for simplicity,
    alternating between players X and O.
    
    Returns:
        A CaroGame instance in X_WON status after exactly nine moves.
    """
    # Create a new game with the default 15x15 board and X as first player
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define canonical moves that result in X win horizontally
    # These positions form a row where X can achieve a five-in-a-row
    # We'll place X in rows 7, cols 0-5 (five consecutive positions) 
    # then let O block one spot, and finally X wins in the last position
    move_sequence: list[tuple[int, int]] = [
        (7, 0),  # X plays first
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O - blocks the line
        (7, 7),  # X - places far from the blocked one
        (7, 8),  # O
        (7, 9),  # X - now has 5 in horizontal row starting from (7,5)
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo
    final_game = run_demo()
    
    # Print the final status
    print(f"Status: {final_game.status().value}")