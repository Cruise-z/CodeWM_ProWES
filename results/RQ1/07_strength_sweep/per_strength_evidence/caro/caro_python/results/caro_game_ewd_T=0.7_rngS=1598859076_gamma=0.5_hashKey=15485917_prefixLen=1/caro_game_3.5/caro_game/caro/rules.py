"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal,
    vertical, and two diagonals, counting the contiguous stones including
    the newly placed one.

    Args:
        board: The board instance to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of five or more stones exists in any direction,
        False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    )

    for d_row, d_col in directions:
        count = 1  # Count the newly placed stone
        
        # Check in the positive direction (e.g., right, down-right)
        r, c = row + d_row, col + d_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += d_row
            c += d_col
            
        # Check in the negative direction (e.g., left, up-left)
        r, c = row - d_row, col - d_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= d_row
            c -= d_col
            
        # If we have 5 or more stones in a line, we have a win
        if count >= 5:
            return True
            
    return False