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
        board: The board instance to analyze.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are five or more contiguous stones in any direction,
        including the newly placed one; False otherwise.

    Note:
        This function assumes that the placement at (row, col) is valid
        and that the cell is occupied by the specified player. It does not
        perform any bounds checking or validity checks.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    )

    for delta_row, delta_col in directions:
        count = 1  # Start with 1 to count the placed stone itself

        # Check positive direction (from placed stone outward)
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check negative direction (from placed stone backward)
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we found 5 or more stones in a line, we have a win
        if count >= 5:
            return True

    return False