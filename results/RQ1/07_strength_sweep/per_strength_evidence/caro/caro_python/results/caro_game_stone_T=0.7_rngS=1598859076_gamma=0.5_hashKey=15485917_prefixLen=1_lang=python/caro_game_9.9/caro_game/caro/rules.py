"""Pure Rule definitions for the Caro game.

This module provides the core win detection logic for the Caro game.
The primary exported function checks if a particular move leads to a win
by examining all four cardinal directions for five or more连续 pieces.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win.

    This evaluates all four cardinal directions (horizontal, vertical,
    and two diagonals) to count the longest contiguous sequence of
    player's stones including the newly placed one.

    Args:
        board: The board to examine.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player placing the stone.

    Returns:
        True if a win condition is met (5 or more in a row), False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Right
        (1, 0),   # Down
        (1, 1),   # Down-Right
        (-1, 1),  # Up-Right
    )

    # Check each direction
    for dr, dc in directions:
        count = 1  # Start with 1 to include the current stone

        # Check positive direction
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc

        # Check negative direction
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= dr
            c -= dc

        # Win condition: at least 5 stones in a sequence
        if count >= 5:
            return True

    return False