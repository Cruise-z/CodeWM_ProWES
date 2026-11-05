"""Pure rule implementations for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines four principal directions: horizontal, vertical,
    and two diagonals. It counts the number of consecutive stones including
    the newly placed one.

    Args:
        board: The game board to analyze.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones in any direction,
        False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (1, -1))

    for dr, dc in directions:
        count = 1  # Count the newly placed stone

        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        if count >= 5:
            return True

    return False