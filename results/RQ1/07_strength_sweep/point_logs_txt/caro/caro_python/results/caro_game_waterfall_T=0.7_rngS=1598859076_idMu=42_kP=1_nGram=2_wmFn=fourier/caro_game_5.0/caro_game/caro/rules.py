"""Pure rules for detecting wins in the Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def _count_consecutive(
    board: Board, start_row: int, start_col: int, delta_row: int, delta_col: int, player: Player
) -> int:
    """Count consecutive stones of the same player in a given direction.

    This helper function starts from a position and follows a direction
    to count how many consecutive stones belong to the specified player,
    including the starting position itself.

    Args:
        board: The board instance to check.
        start_row: The starting row index.
        start_col: The starting column index.
        delta_row: The row step in the direction (0, 1, -1).
        delta_col: The column step in the direction (0, 1, -1).
        player: The player whose stones to count.

    Returns:
        The count of consecutive stones in the given direction, including the start position.
    """
    count = 1  # Count the starting position
    row, col = start_row + delta_row, start_col + delta_col

    while board.in_bounds(row, col) and board.get_cell(row, col) == player:
        count += 1
        row += delta_row
        col += delta_col

    return count


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at the given position creates five or more in a row.

    This checks all four principal directions:
    horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts consecutive stones including the newly placed one.

    Args:
        board: The board instance to check.
        row: The row index of the position being checked.
        col: The column index of the position being checked.
        player: The player to check for a line of five or more.

    Returns:
        True if there are five or more stones in a line through (row, col),
        False otherwise.
    """
    # Define the four directions to check:
    # (row_delta, col_delta)
    directions: List[Tuple[int, int]] = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    # For each direction, count consecutive stones in that direction
    # from the position, and also in the opposite direction
    for delta_row, delta_col in directions:
        if _count_consecutive(board, row, col, delta_row, delta_col, player) >= 5:
            return True

    return False