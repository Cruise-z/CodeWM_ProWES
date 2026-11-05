"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal, vertical,
    and two diagonals, counting the number of consecutive stones including the
    newly placed one.

    Args:
        board: The game board to evaluate.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of five or more stones exists in any direction, False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    )

    # For each direction, count the number of consecutive stones
    for delta_row, delta_col in directions:
        count = 1  # Start with 1 to include the newly placed stone

        # Count in the positive direction (e.g., right if delta_row=0, delta_col=1)
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Count in the negative direction (e.g., left if delta_row=0, delta_col=1)
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we have 5 or more stones in this direction, we have a win
        if count >= 5:
            return True

    return False