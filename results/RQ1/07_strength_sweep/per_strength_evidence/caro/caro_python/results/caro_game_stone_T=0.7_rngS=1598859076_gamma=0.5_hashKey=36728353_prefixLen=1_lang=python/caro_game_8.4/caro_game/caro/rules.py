"""Pure rules implementation for Caro game win detection."""

from typing import List, Optional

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

    Args:
        board: Board instance containing game grid.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional change in rows (0, 1, or -1).
        delta_col: Directional change in columns (0, 1, or -1).
        player: Player whose stones we're counting.

    Returns:
        True if a sequence of 5 or more stones exists in this direction.
    """
    count = 0
    current_row, current_col = start_row, start_col
    
    while (
        board.in_bounds(current_row, current_col) and
        board.get_cell(current_row, current_col) == player
    ):
        count += 1
        current_row += delta_row
        current_col += delta_col
    
    return count >= 5


def has_five_or_more(
    board: Board,
    row: int,
    col: int,
    player: Player,
) -> bool:
    """Determine if a newly placed stone results in a winning sequence.

    Checks four primary directions: horizontally, vertically, and two diagonally.
    Counts include the newly placed stone at (row, col).

    Args:
        board: Board instance containing game grid.
        row: Row coordinate of the newly placed stone.
        col: Column coordinate of the newly placed stone.
        player: Player whose stones we're checking for a sequence.

    Returns:
        True if the placement forms five or more stones in succession in one
        direction; False otherwise.
    """
    directions = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal down-right
        (-1, 1), # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        if _check_direction(board, row, col, delta_row, delta_col, player):
            return True
    
    return False