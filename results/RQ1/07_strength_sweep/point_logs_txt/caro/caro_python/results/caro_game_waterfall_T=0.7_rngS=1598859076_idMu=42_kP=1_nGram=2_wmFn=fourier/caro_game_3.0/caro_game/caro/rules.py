"""Pure rules for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines the four principal directions from the given position
    to count how many contiguous stones (including the newly placed one) form
    a line. It returns True if the count is 5 or more.

    Args:
        board: The game board instance.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player whose stone was just placed.

    Returns:
        True if there are 5 or more stones in a line through (row, col),
        False otherwise.
    """
    # Define the four directions: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    )

    # For each direction, count consecutive stones including the new one
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone

        # Count in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col

        # Count in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col

        if count >= 5:
            return True

    return False