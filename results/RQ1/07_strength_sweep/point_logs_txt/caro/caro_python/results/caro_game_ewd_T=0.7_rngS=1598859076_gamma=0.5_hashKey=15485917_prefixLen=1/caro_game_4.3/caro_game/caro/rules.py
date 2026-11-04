"""Pure rules for determining game outcomes in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal, vertical,
    and two diagonals, counting the number of consecutive stones including the
    newly placed one. It returns True if any direction has five or more stones.

    Args:
        board: The board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of five or more stones exists in any direction;
        False otherwise.

    Note:
        This is a pure function with no side effects.
        The board should be modified before calling this function.
        The caller is responsible for validating that the placement is legal,
        i.e., the cell at (row, col) is empty and within bounds.
    """
    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Right
        (1, 0),   # Down
        (1, 1),   # Down-Right
        (-1, 1),  # Up-Right
    )

    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone

        # Check positive direction (e.g., right, down-right)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check negative direction (e.g., left, up-left)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        if count >= 5:
            return True

    return False