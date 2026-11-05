"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) emanating from the newly placed stone
    to determine if a winning line (5 or more stones) exists.

    Args:
        board: The game board to analyse.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones belonging to the player exists
        after placing the stone at (row, col), False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    # For each direction, count consecutive stones including the newly placed one
    for d_row, d_col in directions:
        count = 1  # Start with 1 for the newly placed stone

        # Count in the positive direction
        r, c = row + d_row, col + d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += d_row
            c += d_col

        # Count in the negative direction
        r, c = row - d_row, col - d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= d_row
            c -= d_col

        # If we found 5 or more stones in a line, we have a win
        if count >= 5:
            return True

    return False