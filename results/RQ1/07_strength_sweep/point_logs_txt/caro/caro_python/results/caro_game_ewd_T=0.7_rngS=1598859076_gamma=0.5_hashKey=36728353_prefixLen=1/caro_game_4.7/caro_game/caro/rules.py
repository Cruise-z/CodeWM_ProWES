"""Pure rules implementation for the Caro game.

This module contains the logic for determining win conditions in a Caro game.
The primary function checks if a newly placed piece results in five or more
connected pieces in any of the four principal directions.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    This function examines the board to determine if the most recent move
    created a sequence of five or more stones connected horizontally,
    vertically, or diagonally.

    Args:
        board: The Board instance representing the current game state.
        row: The row coordinate of the most recently placed piece.
        col: The column coordinate of the most recently placed piece.
        player: The player who placed the most recent piece.

    Returns:
        True if the placed piece results in five or more connected pieces
        in any of the four principal directions (horizontal, vertical, 
        and two diagonals), False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    if board.get_cell(row, col) != player:
        return False
        
    # Directions: (row_delta, col_delta)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the placed piece itself
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False