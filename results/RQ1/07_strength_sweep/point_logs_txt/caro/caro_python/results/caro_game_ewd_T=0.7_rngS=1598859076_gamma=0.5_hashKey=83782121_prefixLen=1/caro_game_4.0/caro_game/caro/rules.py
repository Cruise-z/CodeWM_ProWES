"""Pure rules implementation for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions: horizontal, vertical,
    diagonal down-right, and diagonal up-right. The count includes the newly
    placed stone at (row, col).

    Args:
        board: The game board to check.
        row: The row coordinate of the move.
        col: The column coordinate of the move.
        player: The player who made the move.

    Returns:
        True if a line of 5 or more stones exists in any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for delta_row, delta_col in directions:
        # Count stones in the positive direction
        count_pos = 1  # Include the newly placed stone
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count_pos += 1
            r += delta_row
            c += delta_col

        # Count stones in the negative direction
        count_neg = 0
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count_neg += 1
            r -= delta_row
            c -= delta_col

        # Total count is the sum of both directions plus the placed stone
        total_count = count_pos + count_neg
        if total_count >= 5:
            return True

    return False