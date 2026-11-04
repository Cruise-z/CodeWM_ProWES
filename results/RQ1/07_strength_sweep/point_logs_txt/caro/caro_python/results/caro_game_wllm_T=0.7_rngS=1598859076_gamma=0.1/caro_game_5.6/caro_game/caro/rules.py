"""Pure rules for the Caro game, specifically win detection."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right. The count includes the newly placed stone.

    Args:
        board: The game board to analyze.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones of the same player in any
        of the four directions, including the newly placed one. False otherwise.
    """
    # Four directions: (row_delta, col_delta)
    directions = [
        (0, 1),   # Horizontal
        (1, 0),   # Vertical
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for row_delta, col_delta in directions:
        count = 1  # Count the newly placed stone itself

        # Check in the forward direction
        r, c = row + row_delta, col + col_delta
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += row_delta
            c += col_delta

        # Check in the backward direction
        r, c = row - row_delta, col - col_delta
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= row_delta
            c -= col_delta

        if count >= 5:
            return True

    return False