"""Pure rules implementation for Caro game win detection.

This module contains the logic for determining if a game position represents
a win for the player who just made the last move. The implementation is
side-effect free and purely functional, making it easily testable and
reusable in other contexts.
"""

from typing import Optional, Tuple

from .board import Board
from .types import Player


def _check_direction(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
    player: Player,
) -> bool:
    """Check if a sequence of five or more stones exists in one direction.

    This helper function counts consecutive stones starting from a given
    position and extending in one of the cardinal or diagonal directions.

    Args:
        board: The Board instance on which to check.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional change in rows (0, 1, or -1 for H/V/DIAG).
        delta_col: Directional change in columns (0, 1, or -1 for H/V/DIAG).
        player: Player whose stones we're counting.

    Returns:
        True if the player has five or more stones in this direction,
        not counting the starting stone. False otherwise.
    """
    count = 0
    current_row, current_col = start_row + delta_row, start_col + delta_col
    
    while (
        board.in_bounds(current_row, current_col) and 
        board.get_cell(current_row, current_col) == player
    ):
        count += 1
        current_row += delta_row
        current_col += delta_col
    
    return count >= 4  # Count includes the starting stone, so 4 more means 5 total.


def _check_win_in_directions(
    board: Board,
    row: int,
    col: int,
    player: Player,
) -> bool:
    """Determine if a newly placed stone results in a winning position.

    Checks for sequences of length at least 5 in all four primary directions:
     - Horizontal (right)
     - Vertical (down)
     - Diagonal Down-Right (dr)
     - Diagonal Up-Right (ur)

    Args:
        board: Board on which to check.
        row: Current player's move's row.
        col: Current player's move's col.
        player: Player whose stones we're checking for a winning sequence.

    Returns:
        True if the player wins due to this last move, False otherwise.
    """
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        if _check_direction(board, row, col, delta_row, delta_col, player):
            return True
    return False


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Determine if the last move resulted in a winning sequence.

    This function checks all four primary axes (horizontally, vertically,
    and two diagonally) to detect if the player who placed a stone at
    (row, col) now has five or more stones in succession.

    Args:
        board: Board on which the last move took place.
        row: Coordinate where the last move was played.
        col: Coordinate where the last move was played.
        player: Player whose recent move we are validating for a win.

    Returns:
        True if the player wins as result of placing at (row, col),
        False otherwise.
    """
    return _check_win_in_directions(board, row, col, player)