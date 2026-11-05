"""Pure rules implementation for Caro game winning conditions.

This module contains the logic for determining if a given move creates
five or more stones in a row in any of the four cardinal directions.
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
    player: Player
) -> bool:
    """Check if a sequence of same-colored stones exists in one direction.

    Args:
        board: The game board to check.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional change in rows (0, 1, or -1 forhorizontal, vertical, diagonal).
        delta_col: Directional change in columns.
        player: Player whose stones we're counting.

    Returns:
        True if five or more stones (inclusive of the starting stone)
        exist in this direction, False otherwise.
    """
    count = 0
    current_row, current_col = start_row, start_col
    
    while (
        board.inBounds(current_row, current_col) and
        board.getCell(current_row, current_col) == player
    ):
        count += 1
        current_row += delta_row
        current_col += delta_col
    
    return count >= 5


def has_five_or_more(
    board: Board,
    row: int,
    col: int,
    player: Player
) -> bool:
    """Determine if playing at (row, col) creates a winning sequence.

    Checks for a sequence of five or more stones in ANY of the
    four primary cardinal/semi-cardinal directions:
     - Horizontal (0, 1)
     - Vertical (1, 0)
     - Diagonal Down-Right (1, 1)
     - Diagonal Up-Right (-1, 1)

    Args:
        board: Board state.
        row: Coordinate where new stone is to placed.
        col: Coordinate where new stone is to placed.
        player: Player placing new stone.

    Returns:
        True if a sequence of five or more stones exists in one of
         four primary direction, False otherwise.
    """
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical Down
        (1, 1),  # Diagonal Down-Right
        (-1, 1), # Diagonal Up-Right
    )

    for delta_row, delta_col in directions:
        if _check_direction(board, row, col, delta_row, delta_col, player):
            return True
    return False