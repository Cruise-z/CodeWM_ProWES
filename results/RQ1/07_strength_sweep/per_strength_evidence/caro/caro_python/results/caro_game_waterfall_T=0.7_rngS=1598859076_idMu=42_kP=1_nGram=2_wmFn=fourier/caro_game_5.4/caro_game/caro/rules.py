"""Pure rules for detecting wins in the Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5+ consecutive stones.

    This function checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). It counts the placed stone plus existing stones.

    Args:
        board: The board instance to check.
        row: The row index of the new stone placement.
        col: The column index of the new stone placement.
        player: The player placing the stone.

    Returns:
        True if there are 5 or more consecutive stones in any of the four directions,
        False otherwise. The count includes the newly placed stone.
    """
    # Define the four directions to check: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Count the new stone we're placing

        # Check positive direction
        current_row, current_col = row + delta_row, col + delta_col
        while board.in_bounds(current_row, current_col):
            if board.get_cell(current_row, current_col) == player:
                count += 1
                current_row += delta_row
                current_col += delta_col
            else:
                break

        # Check negative direction
        current_row, current_col = row - delta_row, col - delta_col
        while board.in_bounds(current_row, current_col):
            if board.get_cell(current_row, current_col) == player:
                count += 1
                current_row -= delta_row
                current_col -= delta_col
            else:
                break

        if count >= 5:
            return True

    return False