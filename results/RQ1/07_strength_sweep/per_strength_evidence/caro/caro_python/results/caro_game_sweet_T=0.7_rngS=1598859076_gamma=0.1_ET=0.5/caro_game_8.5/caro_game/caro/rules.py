"""Pure rules for the Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    A line is formed by contiguous stones of the same player in any of the
    four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right.

    Args:
        board: The game board.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if placing the stone creates a line of 5 or more stones,
        False otherwise.
    """
    # Four directions: Right, Down, Down-Right, Up-Right
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for row_dir, col_dir in directions:
        count = 1  # Start with the newly placed stone

        # Count in forward direction
        r, c = row + row_dir, col + col_dir
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r + row_dir, c + col_dir

        # Count in backward direction
        r, c = row - row_dir, col - col_dir
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r - row_dir, c - col_dir

        if count >= 5:
            return True

    return False