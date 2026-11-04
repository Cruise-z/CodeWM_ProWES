"""Pure rules implementation for the Caro game.

This module contains the core winning condition detection logic without
any dependencies on game orchestration or external state, ensuring it
can be reused and tested independently.
"""

# The module follows the domain decomposition where pure rules are separate
# from engine logic and cannot import from engines or entrypoints. This ensures
# clean dependency structure and prevents cyclic imports.

__all__ = ["has_five_or_more"]

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line of 5 or more stones.

    This function examines the board in all four cardinal directions (horizontal,
    vertical, and two diagonals) to detect if the newly placed stone completes
    a sequence of five or more stones belonging to the same player.

    Args:
        board (Board): The game board to analyze.
        row (int): The target row coordinate of the newly placed stone.
        col (int): The target column coordinate of the newly placed stone.
        player (Player): The player who placed the stone.

    Returns:
        bool: True if a winning sequence of 5 or more stones exists through
              the placed stone in any of the 4 primary directions. False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    # Define the 4 main directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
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