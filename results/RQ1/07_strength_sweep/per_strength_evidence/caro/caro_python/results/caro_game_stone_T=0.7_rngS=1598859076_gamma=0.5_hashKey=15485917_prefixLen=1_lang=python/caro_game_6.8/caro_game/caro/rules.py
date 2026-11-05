"""Pure rule implementations for the Caro game.

This module provides the core rule function for determining if a
player has won by placing their stone at a specific location.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions from the newly placed
    stone: horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts the number of consecutive stones belonging to the same player,
    including the newly placed one, and returns True if this count is at least 5.

    Args:
        board: The board where the stone is to be placed
        row: The row index of the newly placed stone
        col: The column index of the newly placed stone
        player: The player placing the stone

    Returns:
        True if a line of 5 or more stones is formed, False otherwise
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    )

    # Check each direction
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly placed stone

        # Check positive direction (e.g. to the right, down, etc.)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check negative direction (e.g. to the left, up, etc.)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we have 5 or more stones in a line, we have a win
        if count >= 5:
            return True

    return False