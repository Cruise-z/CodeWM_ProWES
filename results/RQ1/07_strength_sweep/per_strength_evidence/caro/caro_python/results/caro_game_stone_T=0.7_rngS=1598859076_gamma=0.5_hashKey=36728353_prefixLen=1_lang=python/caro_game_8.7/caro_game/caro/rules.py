"""Pure rules implementation for Caro game win detection."""

from typing import List, Tuple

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
        board: Board state.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional change in rows per step.
        delta_col: Directional change in columns per step.
        player: Player whose stones we're counting.

    Returns:
        True if a sequence of 5 or more stones exists in this direction,
        False otherwise.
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


def _check_directions(
    board: Board,
    row: int,
    col: int,
    player: Player,
) -> bool:
    """Check all four primary directions from a given position.

    Args:
        board: Board state.
        row: Starting row coordinate.
        col: Starting column coordinate.
        player: Player whose stones we're checking.

    Returns:
        True if a sequence of 5 or more stones exists in one of the directions,
        False otherwise.
    """
    directions: List[Tuple[int, int]] = [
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
    """Determine if placing player at (row, col) creates a winning sequence.

    Checks if the newly placed stone results in a sequence of five or more
    contiguous pieces in one of the principal directions:
        - Horizontal (right)
        - Vertical (down)
        - Diagonal (down-right)
        - Anti-diagonal (up-right)

    Args:
        board: Current state of the board.
        row: Coordinate where stone would go.
        col: Coordinate where stone would go.
        player: Player placing thestone.

    Returns:
        True if the resulting configuration has five or more stones in one
        direction, False otherwise.
    """
    return _check_directions(board, row, col, player)