"""
Pure rule definitions for the Caro game implementation.

This module contains the core game rule functions, specifically the win detection
logic that checks if a player has formed a continuous line of at least five stones
in any of the four principal directions (horizontal, vertical, diagonal down-right,
diagonal up-right) after placing a stone.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line of 5 or more stones.
    
    This function checks all four principal directions from the newly placed stone:
    - Horizontal (left and right)
    - Vertical (up and down)  
    - Diagonal down-right (bottom-left to top-right)
    - Diagonal up-right (top-left to bottom-right)
    
    A win is detected when there are at least 5 stones in a continuous line
    including the newly placed one. The check counts all adjacent stones of the
    same player in each direction until a boundary or a different player is hit.
    
    Args:
        board (Board): The game board to check.
        row (int): The zero-based row index of the most recently placed stone.
        col (int): The zero-based column index of the most recently placed stone.
        player (Player): The player whose stone was placed at (row, col).
        
    Returns:
        bool: True if the player has 5 or more stones in a continuous line
              originating from (row, col), False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    if board.get_cell(row, col) != player:
        return False
    
    # Directions: (row_delta, col_delta) for checking lines in 4 directions
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for dr, dc in directions:
        # Count stones in this direction, including the current one
        count = 1  # Start with 1 for the current stone
        
        # Check positive direction (forward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check negative direction (backward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found 5 or more in a continuous line, return True
        if count >= 5:
            return True
            
    return False