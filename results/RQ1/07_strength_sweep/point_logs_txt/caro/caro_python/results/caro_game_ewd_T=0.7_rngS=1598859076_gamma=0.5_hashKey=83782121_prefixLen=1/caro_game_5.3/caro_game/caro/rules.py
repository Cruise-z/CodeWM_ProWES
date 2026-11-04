"""
Rule implementations for the Caro game.

This module provides the pure functions that define the winning condition
for the Caro game, specifically checking if a player has five or more
consecutive stones in any of the four principal directions.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    This function evaluates all four principal directions (horizontal,
    vertical, and two diagonals) from the given position and determines
    if the placement leads to a win condition.
    
    Args:
        board: The game board to evaluate.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.
        
    Returns:
        bool: True if the player has five or more consecutive stones in
        any direction from (row, col); False otherwise.
    """
    # Direction vectors for the four principal axes
    # (row_delta, col_delta) for horizontal, vertical, and diagonals
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each of the four directions, count how many stones (including
    # the newly placed one) are in a row
    for delta_row, delta_col in directions:
        # Start counting including the recently placed stone
        count = 1
        
        # Check in the forward direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
            
        # Check in the backward direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
            
        # If we've found five or more stones in a row (including this one),
        # this is a win condition
        if count >= 5:
            return True
            
    # If none of the directions produced a win, return false
    return False