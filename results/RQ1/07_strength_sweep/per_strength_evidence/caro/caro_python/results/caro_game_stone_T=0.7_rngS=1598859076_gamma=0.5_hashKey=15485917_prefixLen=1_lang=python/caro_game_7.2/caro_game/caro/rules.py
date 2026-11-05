"""Pure win detection rules for the Caro game.

This module implements the core rule for determining if a move
results in a win by checking for five or more consecutive stones
in any of the four cardinal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win.

    A win is defined as five or more consecutive stones in a row,
    column, or diagonal. This checks all four principal directions:
    horizontal, vertical, diagonal-down-right, and diagonal-up-right.

    Args:
        board: The current board state.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player placing the stone.

    Returns:
        True if a win condition is met, False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down, diagonal-up
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal-down-right
        (-1, 1)   # diagonal-up-right
    )

    # Check each direction
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly placed stone

        # Check in positive direction
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc

        # Check in negative direction
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= dr
            c -= dc

        # Win condition: at least 5 stones in a line
        if count >= 5:
            return True

    return False