"""Pure rules for the Caro game."""

from typing import List

from .board import Board
from .types import Player


def _count_consecutive(board: Board, start_row: int, start_col: int, delta_row: int, delta_col: int, player: Player) -> int:
    """Count consecutive stones of the same player in a given direction.

    Starts from (start_row, start_col) and moves in the direction specified by
    (delta_row, delta_col), counting how many consecutive stones belong to the given player,
    including the starting position. The count does not include the opponent's stones.

    Args:
        board: The board instance to check.
        start_row: Starting row index.
        start_col: Starting column index.
        delta_row: Row delta (1 for down, -1 for up, 0 for horizontal).
        delta_col: Column delta (1 for right, -1 for left, 0 for vertical).
        player: The player whose stones to count.

    Returns:
        The number of consecutive stones belonging to `player` in this direction, inclusive of the start position.
    """
    count = 0
    row, col = start_row, start_col

    # Count in forward direction
    while board.in_bounds(row, col) and board.get_cell(row, col) == player:
        count += 1
        row += delta_row
        col += delta_col

    return count


def _has_five_or_more_in_direction(board: Board, row: int, col: int, delta_row: int, delta_col: int, player: Player) -> bool:
    """Check if there are five or more stones in a particular direction from a position.

    This considers the current position as the start point, and looks in a single direction
    to count consecutive stones.

    Args:
        board: The board instance to check.
        row: The row index of the position.
        col: The column index of the position.
        delta_row: The row direction step (+1, -1, or 0).
        delta_col: The column direction step (+1, -1, or 0).
        player: The player whose stones to check.

    Returns:
        Whether the count of consecutive stones in this direction is five or more.
    """
    return _count_consecutive(board, row, col, delta_row, delta_col, player) >= 5


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) results in a line of five or more stones.

    This checks in all four primary directions:
    - Horizontal: (0, 1)
    - Vertical: (1, 0)
    - Diagonal down-right: (1, 1)
    - Diagonal up-right: (-1, 1)

    It considers the new stone placed at (row, col) as the start of any potential lines.

    Args:
        board: The board instance to check.
        row: The row index of the position.
        col: The column index of the position.
        player: The player who is about to place a stone there.

    Returns:
        Whether the new stone completes a line of five or more stones for that player in any of the four directions.

    Raises:
        AssertionError: if the position (row, col) is invalid or occupied (not checked directly here but expected
           by calling code to check prior).
    """
    directions = [
        (0, 1),   # Horizontal Right
        (1, 0),   # Vertical Down
        (1, 1),   # Diagonal Down-Right
        (-1, 1),  # Diagonal Up-Right
    ]
    return any(
        _has_five_or_more_in_direction(board, row, col, delta_row, delta_col, player)
        for delta_row, delta_col in directions
    )