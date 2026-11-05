"""Pure rule implementation for detecting winning conditions in Caro game.

This module contains the core logic for checking if a player has won
by forming five or more contiguous stones in any of the four cardinal directions.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms five or more contiguous stones.

    Checks all four primary directions: horizontal, vertical, and two diagonals.
    The stone placed at (row, col) is included in the count.

    Args:
        board: The game board where the check is performed.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone was just placed.

    Returns:
        True if there are at least 5 contiguous stones belonging to the same player
        in any direction, False otherwise.

    The function checks:
    - Horizontal (left to right)
    - Vertical (top to bottom)
    - Diagonal (top-left to bottom-right)
    - Diagonal (top-right to bottom-left)
    """
    # Define the four directions: horizontal, vertical, and two diagonals
    directions: List[Tuple[int, int]] = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for delta_row, delta_col in directions:
        # Count consecutive stones starting from the placed stone
        count = 1  # Count includes the newly placed stone

        # Count in the positive direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col

        # Count in the negative direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col

        # If count is five or more, we have a win
        if count >= 5:
            return True

    return False