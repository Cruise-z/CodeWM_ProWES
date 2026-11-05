"""Pure rules for the Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board state.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player making the move.

    Returns:
        True if placing the stone creates a line of 5 or more stones,
        False otherwise.
    """
    # Four directions: right, down, down-right, up-right
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for row_dir, col_dir in directions:
        count = 1  # Count the newly placed stone

        # Check in forward direction
        r, c = row + row_dir, col + col_dir
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += row_dir
            c += col_dir

        # Check in backward direction
        r, c = row - row_dir, col - col_dir
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= row_dir
            c -= col_dir

        if count >= 5:
            return True

    return False