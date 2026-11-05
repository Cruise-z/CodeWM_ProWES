"""Pure rules implementation for Caro game logic.

This module contains pure functions that define the win condition
without any side effects or state mutations.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def _count_direction(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
    player: Player,
) -> int:
    """Count consecutive stones in one direction including the starting point.

    Args:
        board: Board instance containing game state.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional offset for rows (0, 1, or -1).
        delta_col: Directional offset for columns (0, 1, or -1).
        player: Player whose stones we're counting.

    Returns:
        Number of consecutive stones belonging to ``player`` in this direction,
        INCLUDING the starting stone.
    """
    count = 0
    current_row, current_col = start_row, start_col
    
    while True:
        if not board.in_bounds(current_row, current_col):
            break
        if board.get_cell(current_row, current_col) != player:
            break
        count += 1
        current_row += delta_row
        current_col += delta_col
    
    return count


def _check_line(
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
        start_col: Starting col coordinate.
        delta_row: Directional offset for rows (0, 1, or -1).
        delta_col: Directional offset for columns (0, 1, or -1). 
        player: Player whose stones we're checking.

    Returns:
        True if a sequence of 5 or more stones exists in this direction,
        False otherwise.
    """ 
    if not board.in_bounds(start_row, start_col) or \
       board.get_cell(start_row, start_col) != player:
        return False
        
    count = _count_direction(board, start_row, start_col, 
                                delta_row, delta_col, player)
    return count >= 5


def has_five_or_more(
    board: Board,
    row: int,
    col: int,
    player: Player,
) -> bool:
    """Determine if playing a stone at (row, col) creates a winning sequence.

    Checks if the newly placed stone completes 5 or more stones in one of the
    four primary cardinal or diagonal lines (horizontal, vertical, diagonal
    downward right, diagonal upward right).

    Args:
        board: Current state of the board.
        row: Coordinate where stone would be played.
        col: Coordinate where stone would be played.
        player: Player making the play.

    Returns:
        True if the placement results in winning sequence (5+ in-a-row), False otherwise.
    """ 
    if not board.in_bounds(row, col):
        return False
        
    directions: List[Tuple[int, int]] = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down  
        (1, 1),  # Diagonal down-right
        (-1, 1), # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        if _check_line(board, row, col, delta_row, delta_col, player):
            return True
    
    return False