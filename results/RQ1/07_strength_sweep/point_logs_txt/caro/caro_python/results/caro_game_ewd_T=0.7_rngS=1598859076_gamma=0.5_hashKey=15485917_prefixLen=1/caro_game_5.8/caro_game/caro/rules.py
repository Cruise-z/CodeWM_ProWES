"""Pure rules for determining game outcomes in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal, vertical,
    and two diagonals, counting the total number of consecutive stones including
    the newly placed one at (row, col).

    Args:
        board: The board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone at (row, col).

    Returns:
        True if a horizontal, vertical, or diagonal line of five or more stones
        exists including the newly placed one; False otherwise.

    Note:
        This is a pure function with no side effects.
        It only accesses board state through allowed methods.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down-right,
    # and diagonal-up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    )

    # Check each direction for a potential winning line
    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone

        # Check positive direction (from the placed stone outward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check negative direction (from the placed stone outward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we have 5 or more stones in a line, we have a win
        if count >= 5:
            return True

    return False