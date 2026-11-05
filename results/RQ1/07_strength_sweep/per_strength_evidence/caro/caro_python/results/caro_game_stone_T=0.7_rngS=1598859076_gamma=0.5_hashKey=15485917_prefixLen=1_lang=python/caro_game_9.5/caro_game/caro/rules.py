"""Pure win detection rules for the Caro game.

This module provides the core rule for determining if a position
results in a win by placing stones in a straight line.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    A win is defined as five or more consecutively positioned stones
    in a straight line: horizontal, vertical, or diagonal.

    This is a pure function with no side effects. It only accesses
    the board through its published methods and doesn't modify any data.

    Args:
        board: The board to examine.
        row: The row index where the stone is to be placed.
        col: The column index where the stone is to be placed.
        player: The player placing the stone.

    Returns:
        True if a win condition is met, False otherwise.
    """

    if not board.in_bounds(row, col):
        # This shouldn't happen in a valid sequence, as
        # the engine would have validated before invoking us.
        raise ValueError("Attempted check outside board bounds.")

    if not board.is_empty(row, col):
        raise ValueError("Attempted check at a non-empty position.")

    # Define the four directional vectors: horizontal, vertical,
    # and two diagonals
    dirs: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for dr, dc in dirs:
        count = 1  # Start counting the placed stone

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

        if count >= 5:
            return True

    return False