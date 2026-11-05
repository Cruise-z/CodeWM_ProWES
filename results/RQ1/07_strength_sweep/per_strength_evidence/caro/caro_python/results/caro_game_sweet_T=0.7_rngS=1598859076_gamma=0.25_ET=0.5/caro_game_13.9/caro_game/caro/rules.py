"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    A line is formed by counting contiguous stones inclusively starting from
    the newly placed stone in the given direction.
    All four principal directions are checked for any continuous line:

    Horizontal    : (0, 1)
    Vertical      : (1, 0)
    Diagonal DR   : (1, 1)
    Diagonal UR   : (-1, 1)

    Args:
        board: The game board on which to check.
        row: The row indexwhere the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player making the move.

    Returns:
        True if a line of 5 or more stones exists in any cardinal or diagonal
        direction from the newly placed stone.
    """
    # Four directions: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for d_row, d_col in directions:
        count = 1  # Count the newly placed stone itself

        # Check in positive direction
        r, c = row + d_row, col + d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += d_row
            c += d_col

        # Check in negative direction
        r, c = row - d_row, col - d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= d_row
            c -= d_col

        if count >= 5:
            return True

    return False