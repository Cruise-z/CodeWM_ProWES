"""Pure rules implementation for the Caro game."""

from typing import Tuple, List

from .board import Board
from .types import Player


def _check_direction(
    board: Board, row: int, col: int, player: Player, delta_row: int, delta_col: int
) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more in a given direction.

    Args:
        board: The game board.
        row: The row index of the cell being checked.
        col: The column index of the cell being checked.
        player: The player making the move.
        delta_row: Row step for the direction.
        delta_col: Column step for the direction.

    Returns:
        True if placing player at (row, col) creates at least 5 consecutive stones in the given direction.
    """
    count = 1  # Count the stone just placed
    # Check in forward direction
    r, c = row + delta_row, col + delta_col
    while board.in_bounds(r, c) and board.get_cell(r, c) == player:
        count += 1
        r += delta_row
        c += delta_col

    # Check in backward direction
    r, c = row - delta_row, col - delta_col
    while board.in_bounds(r, c) and board.get_cell(r, c) == player:
        count += 1
        r -= delta_row
        c -= delta_col

    return count >= 5


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) results in a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, and two diagonals.

    Args:
        board: The game board.
        row: The row index of the cell being checked.
        col: The column index of the cell being checked.
        player: The player making the move.

    Returns:
        True if placing player at (row, col) creates at least 5 consecutive stones in any direction.
    """
    # Four directions: right, down, down-right, down-left
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (1, -1)]
    return any(
        _check_direction(board, row, col, player, delta_row, delta_col)
        for delta_row, delta_col in directions
    )