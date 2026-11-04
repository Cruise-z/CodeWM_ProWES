"""Pure rules for detecting wins in the Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5+ consecutive stones.

    This function checks all four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    Args:
        board: The board instance to check.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player whose stone was just placed.

    Returns:
        True if there are 5 or more consecutive stones belonging to player in any
        of the four directions, False otherwise.
    """
    # Define the four directions to check: horizontal, vertical, diagonal down-right, diagonal up-right
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself

        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col

        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col

        if count >= 5:
            return True

    return False