"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    It counts the number of consecutive stones including the newly placed one,
    and returns True if the count reaches 5 or more in any direction.

    Args:
        board: The game board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise.
    """
    # Define the four directional vectors to check
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal
        (1, 0),   # vertical
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    )

    # For each direction, we'll count in both directions (positive and negative)
    # and sum up to get the total length of the line through (row, col)
    for d_row, d_col in directions:
        count = 1  # Start with 1 to include the newly placed stone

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

        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True

    return False