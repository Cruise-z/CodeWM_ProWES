"""Pure rules implementation for Caro game winning conditions.

Provides a single, pure function for detecting when a player
has achieved a winning streak.
"""
from typing import List, Optional, Tuple
from .board import Board
from .types import Player


def _count_consecutive(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
    player: Player
) -> int:
    """Count consecutive cells in one direction from starting point.

    Args:
        board: Board state
        start_row: Starting row coordinate
        start_col: Starting col coordinate
        delta_row: Directional change in rows (0, 1, or -1)
        delta_col: Directional change in columns (0, 1, or -1)
        player: Player whose stones we're counting

    Returns:
        number of consecutive cells (including start) matching player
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


def _check_direction(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
    player: Player
) -> bool:
    """Check if a sequence of five or more stones exists in one directional line.

    Args:
        board: Board state
        row: Starting row coordinate
        col: Starting col coordinate
        delta_row: Directional change in rows (0, 1, or -1)
        delta_col: Directional change in columns (0, 1, or -1)
        player: Player whose stones we're checking

    Returns:
        True if the line has five or more stones belonging to this player, False otherwise
    """ 
     # Count in both directions from the starting point
    forwards = _count_consecutive(board, start_row, start_col, 
                                delta_row, delta_col, player)
    backwards = _count_consecutive(board, start_row - delta_row, 
                                start_col - delta_col, 
                                -delta_row, -delta_col, player)
    
    # Subtract 1 because forward and backward counting overlaps on initial point
    total = forwards + backwards - 1
    
    return total >= 5


def has_five_or_more(
    board: Board,
    row: int,
    col: int,
    player: Player
) -> bool:
    """Determine if adding player stone at (row, col) completes 5 or more in-a-row.

    Checks for the existence of 5 or more stones aligned in one of four primary orientations:
        -horizontal (0,   1)
        -vertical   (1,   0)
        -downright  (1,   1)
        -upright    (-1,  1)

    Args:
        board: Board state
        row: row coordinate of new stone placement
        col: col coordinate of new stone placement
        player: Player placing new stone
        
    Returns:
        True if a winning sequence of 5 or more stones exists in one of the directions
    """ 
     directions = [
        (0,  1),  # Horizontal right
        (1,  0),  # Vertical Down
        (1,  1),  # Diagonal Down-Right
       (-1,  1),  # Diagona Up-Right
    ]
    
    for delta_row, delta_col in directions:
        if _check_direction(board, row, col, 
                          delta_row, delta_col, 
                          player):
           return True
    
    return False