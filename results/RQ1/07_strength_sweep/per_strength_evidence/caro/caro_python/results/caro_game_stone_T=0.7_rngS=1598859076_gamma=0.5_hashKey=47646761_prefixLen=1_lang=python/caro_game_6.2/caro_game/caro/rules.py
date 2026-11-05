"""
Pure rule definitions for the Caro game implementation.

This module contains the logic for determining if a player has won
by placing a stone that creates five or more contiguous stones
in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a win condition.

    This function checks if the player has formed a continuous line of
    five or more stones in any of the four principal directions:
    horizontal, vertical, diagonal down-right, and diagonal up-right.

    A win is defined as having at least 5 stones in a continuous line
    including the most recently placed stone.

    Args:
        board: The game board to check.
        row: The row index of the most recently placed stone.
        col: The column index of the most recently placed stone.
        player: The player whose stone was placed.

    Returns:
        True if the player has formed a continuous line of 5 or more stones
        in any direction, False otherwise.

    Note:
        This function assumes that (row, col) is valid and occupied
        by the specified player. It does not perform any validation
        of these prerequisites.
    """
    # Define the four principal directions: 
    # (row_delta, col_delta) pairs for 
    # horizontal, vertical, diagonal-down-right, and diagonal-up-right
    directions = [
        (0, 1),   # Horizontal (left-to-right)
        (1, 0),   # Vertical (top-to-bottom)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the current one
    for row_delta, col_delta in directions:
        # Count stones in the forward direction
        count = 1  # Start with 1 to include current stone
        current_row, current_col = row + row_delta, col + col_delta
        
        while board.in_bounds(current_row, current_col) and \
              board.get_cell(current_row, current_col) == player:
            count += 1
            current_row += row_delta
            current_col += col_delta
        
        # Count stones in the backward direction
        current_row, current_col = row - row_delta, col - col_delta
        while board.in_bounds(current_row, current_col) and \
              board.get_cell(current_row, current_col) == player:
            count += 1
            current_row -= row_delta
            current_col -= col_delta
        
        # If we found 5 or more stones in a continuous line, return True
        if count >= 5:
            return True
    
    return False