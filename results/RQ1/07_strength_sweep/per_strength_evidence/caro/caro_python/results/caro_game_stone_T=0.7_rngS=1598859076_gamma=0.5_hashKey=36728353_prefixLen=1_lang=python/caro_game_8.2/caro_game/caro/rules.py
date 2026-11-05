"""Pure rules implementation for Caro game logic.

This module contains pure functions that define the win condition
without any side effects or state mutations.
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
    """Count consecutive stones of the same player in one direction.

    Args:
        board: Board state to analyze.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional change in rows (0, 1, or -1).
        delta_col: Directional change in columns (0, 1, or -1).
        player: Player whose stones to count.

    Returns:
        Number of consecutive stones (including start position) in this direction.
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
    row: int,
    col: int,
    delta_row: int,
    delta_col: int,
    player: Player
) -> bool:
    """Check if a direction has five or more stones.

    Args:
        board: Board state to analyze.
        row: Starting row coordinate.
        col: Starting column coordinate.
        delta_row: Directional change in rows.
        delta_col: Directional change in columns.
        player: Player to check.

    Returns:
        True if the player has five or more stones in this direction,
        with the starting point counted.
    """
    if not board.in_bounds(row, col):
        return False
        
    if board.get_cell(row, col) != player:
        return False
        
    # Count stones in both directions from the current stone
    forwards = _count_consecutive(board, row, col, delta_row, delta_col, player)
    backwards = _count_consecutive(board, 
                                   row - delta_row, 
                                   col - delta_col, 
                                   -delta_row, 
                                   -delta_col, 
                                   player)
    
    # Subtract one because middle stone is counted twice
    total = forwards + backwards - 1
    return total >= 5


def _check_win_in_directions(
    board: Board,
    row: int,
    col: int,
    player: Player
) -> bool:
    """Check all four possible directions for a winning sequence.

    Args:
        board: Board state.
        row: Current move's row.
        col: Current move's col.
        player: Player making the current move.

    Returns:
        True if player wins with move at (row, col).
    """ 
    directions = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal down-right
        (-1, 1)  # Diagonal up-right
    ]
    
    return any(
        _check_direction(board, row, col, dr, dc, player)
        for dr, dc in directions
    )


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Determine if the specified player wins given this new placement.

    This function checks if the most recent move created a sequence of 5 or more
    contiguous pieces belonging to this player in ANY orthogonal or diagonal line.

    Args:
        board: Board state before this new placement.
        row: Coordinate where new stone is being added.
        col: Coordinate where new stone is being added.
        player: Player making this new placement.

    Returns:
        True if the newly placed stone completes 5-in-a-row for the player,
        False otherwise.
    """ 
    return _check_win_in_directions(board, row, col, player)