"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions (horizontal, vertical,
    and two diagonals) to count how many contiguous stones belonging to the
    given player exist including the newly placed one.

    Args:
        board: The board instance to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more contiguous stones in any direction,
        False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    # For each direction, we'll count the number of consecutive stones
    # including the newly placed one.
    for d_row, d_col in directions:
        count = 1  # Start with 1 to include the placed stone

        # Check in the positive direction
        r, c = row + d_row, col + d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += d_row
            c += d_col

        # Check in the negative direction
        r, c = row - d_row, col - d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= d_row
            c -= d_col

        # If we have 5 or more stones in a row, we have a win
        if count >= 5:
            return True

    return False