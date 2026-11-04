"""Pure rules implementation for Caro game win detection.

This module contains the logic for determining if a given move creates a winning
condition in the Caro game. The implementation checks all four primary directions
(horizontally, vertically, and two diagonals) for sequences of five or more stones.

The function is designed to be stateless and purely functional, taking only the
necessary inputs to determine a win condition without modifying any game state.
"""

# The module follows the domain decomposition where rules are pure and
# must not import from engines or entrypoints. This ensures clean dependency
# structure and prevents cyclic imports.

__all__ = ["has_five_or_more"]

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning sequence of 5 or more stones.

    This function examines all four primary directions (horizontal, vertical, and
    two diagonals) to detect if the newly placed stone connects with at least
    four others in the same line (making it a total of five or more stones).
    
    Args:
        board (Board): The game board containing current stone placements.
        row (int): The row coordinate of the most recent move.
        col (int): The column coordinate of the most recent move.
        player (Player): The player who placed the most recent stone.

    Returns:
        bool: True if a sequence of 5 or more stones exists in any of the
              primary directions from the placed stone. False otherwise.
              
    Example usage:
        # After making a move at row=3, col=3
        if has_five_or_more(my_board, 3, 3, Player.X):
            # Player X has won!
    """

    # Define the four primary direction vectors:
    # Horizontal (right), Vertical (down), Diagonal (down-right), Diagonal (up-right)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself

        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r, c = r + delta_row, c + delta_col

        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r, c = r - delta_row, c - delta_col

        if count >= 5:
            return True

    return False