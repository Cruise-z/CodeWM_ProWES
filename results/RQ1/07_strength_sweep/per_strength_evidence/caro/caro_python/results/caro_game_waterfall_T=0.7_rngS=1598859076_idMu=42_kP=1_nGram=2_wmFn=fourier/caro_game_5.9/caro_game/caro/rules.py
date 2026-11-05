"""Pure rules implementation for Caro game."""

from typing import List

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone creates five or more in a row.

    This function checks all four principal directions:
    horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts the contiguous stones including the newly placed one.

    Args:
        board: The board instance to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player who placed the stone.

    Returns:
        True if there are five or more stones in a line through the new stone,
        False otherwise.
    """
    # Direction vectors: (row_delta, col_delta)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for delta_r, delta_c in directions:
        count = 1  # Count the new stone itself

        # Check in positive direction
        r, c = row + delta_r, col + delta_c
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_r
            c += delta_c

        # Check in negative direction
        r, c = row - delta_r, col - delta_c
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_r
            c -= delta_c

        if count >= 5:
            return True

    return False