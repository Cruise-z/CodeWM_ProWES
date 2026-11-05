"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines四个 principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    A line is formed by counting contiguous stones INCLUDING the newly placed one

    Args:
        board: The game board state.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any cardinal direction,
        False otherwise.
    """
    # Define the four search directions: horiz, vert, diag_dr, diag_ur
    directions: Tuple[Tuple[int, int], ...] =((
        (0, 1),   # right
        (1, 0),   # down
        (1, 1),   # down-right
        (-1, 1)   # up-right
    ))

    count_in_direction = lambda dr, dc: _count_consecutive_stones(
        board, row, col, player, dr, dc
    )

    # Check each direction for a line of 5 or more stone
    for dr, dc in directions:
        count = count_in_direction(dr, dc)
        if count >= 5:
            return True
    return False


def _count_consecutive_stones(
    board: Board, row: int, col: int, player: Player, d_row: int, d_col: int
) -> int:
    """Count consecutive stones INCLUDING the initial position in one direction.

    Starts counting at (row, col) moving in the given direction.
    Direction components (d_row, d_col) map to cardinal directions as defined in the outer function.

    Args:
        board: The game board state.
        row: starting row index.
        col: starting column index.
        player: Player whose stones will be counted.
        d_row: Direction component for row: -1, 0, or 1.
        d_col: Direction component for column: -1, 0, or 1.

    Returns:
        Total number of consecutive stones counting start point and going forward in the given direction.
    """
    count = 1  # Always count the current cell
    pos_row, pos_col = row + d_row, col + d_col

    # Move forward in the given direction from the initial position
    while(
        board.in_bounds(pos_row, pos_col) and
        board.get_cell(pos_row, pos_col) == player
    ):
        count += 1
        pos_row += d_row
        pos_col += d_col

    # Now backtrack in the opposite direction from the initial position
    pos_row, pos_col = row - d_row, col - d_col
    while(
        board.in_bounds(pos_row, pos_col) and
        board.get_cell(pos_row, pos_col) == player
    ):
        count += 1
        pos_row -= d_row
        pos_col -= d_col

    return count