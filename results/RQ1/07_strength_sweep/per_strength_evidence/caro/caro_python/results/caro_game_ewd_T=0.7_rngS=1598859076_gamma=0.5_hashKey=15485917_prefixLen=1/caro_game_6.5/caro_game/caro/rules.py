"""Pure rules for determining game outcomes in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal,
    vertical, and two diagonals, counting the total number of consecutive
    stones including the newly placed one at (row, col).

    Args:
        board: The board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone at (row, col).

    Returns:
        True if a horizontal, vertical, or diagonal sequence of five or more
        stones (including the newly placed one) exists; otherwise, False.
    """
    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    )

    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone

        # Check positive direction (e.g., right for horizontal)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check negative direction (e.g., left for horizontal)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        if count >= 5:
            return True

    return False