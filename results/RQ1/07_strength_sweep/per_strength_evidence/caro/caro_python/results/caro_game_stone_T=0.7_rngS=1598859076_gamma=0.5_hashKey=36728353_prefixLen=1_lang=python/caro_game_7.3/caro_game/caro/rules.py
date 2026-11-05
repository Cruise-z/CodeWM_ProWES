"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move creates a winning
condition by forming five or more stones in a row in any of the four
principal directions.
"""

from typing import Optional, Tuple
from .board import Board
from .types import Player


def _count_direction(
    board: Board, 
    start_row: int, 
    start_col: int, 
    delta_row: int, 
    delta_col: int, 
    player: Player
) -> int:
    """Count consecutive stones in one direction including the starting point.

    Args:
        board: The game board.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Direction step for rows (0, 1, or -1).
        delta_col: Direction step for columns (0, 1, or -1).
        player: Player whose stones we're counting.

    Returns:
        Number of consecutive stones belonging to player in this direction.
    """
    count = 0
    current_row, current_col = start_row, start_col
    
    while board.in_bounds(current_row, current_col) and \
          board.get_cell(current_row, current_col) == player:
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
    player: Player
) -> bool:
    """Check if a line with the specified direction from the starting point contains 5+ consecutive stones.

    Args:
        board: The game board.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Direction step for rows.
        delta_col: Direction step for columns.
        player: Player whose stones we're checking.

    Returns:
        True if the line forms a sequence of 5 or more stones of the specified player.
    """
    # Count in positive direction (starting from the placed stone)
    pos_count = _count_direction(board, start_row, start_col, 
                                delta_row, delta_col, player)
    
    # Count in negative direction (backtracking from the placed stone)
    neg_count = _count_direction(board, 
                                start_row - delta_row, 
                                start_col - delta_col, 
                                -delta_row, -delta_col, 
                                player)

    # Subtract 1 because the starting point is counted twice (once in each direction)
    total_count = pos_count + neg_count - 1
    return total_count >= 5


def has_five_or_more(
    board: Board, 
    row: int, 
    col: int, 
    player: Player
) -> bool:
    """Determine if playing a stone at (row, col) creates a winning sequence.

    Checks for a sequence of five or more stones aligned horizontally,
    vertically, or diagonally, counting from the newly placed stone.

    Args:
        board: Current game board state.
        row: Row index where stone was placed.
        col: Column index where stone was placed.
        player: Player whose stones form that might win.

    Returns:
        True if the player wins; False otherwise.
    """    
    directions = [
        (0,  1),   # Horizontal right
        (1,  0),   # Vertical down
        (1,  1),   # Diagonal down-right
        (-1, 1)    # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        if _check_line(board, row, col, delta_row, delta_col, player):
            return True
    return False