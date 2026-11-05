"""
Pure rule definitions for the Caro game implementation.

This module contains the core game rule functions, specifically the
implementation of the win condition checking logic. The functions in this
module are pure, having no side effects and relying only on inputs provided.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a player's marker at (row, col) results in a winning line.
    
    A winning line is defined as a continuous sequence of at least 5 markers
    belonging to the same player in any of the four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).
    
    This function assumes the cell at (row, col) is valid and occupied
    by the specified player. It counts the number of contiguous stones in
    each direction including the current placement and determines whether
    a winning condition (5+ stones) is met in any direction.
    
    Args:
        board: The game board to check.
        row: The zero-based row index of the cell where the player placed a stone.
        col: The zero-based column index of the cell where the player placed a stone.
        player: The player whose stone is placed at (row, col).
        
    Returns:
        bool: True if placing the player at (row, col) forms a continuous
              sequence of at least 5 stones in any direction for that player,
              False otherwise.
    """
    # Define the four principal directions (horizontal, vertical, diagonal down-right, diagonal up-right)
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]
    
    # For each direction, count consecutive markers including the current one
    for dr, dc in directions:
        # Count the current position itself plus markers in the forward direction
        count = 1  # Start with the current placement
        
        # Forward direction check
        r_forward = row + dr
        c_forward = col + dc
        while board.in_bounds(r_forward, c_forward) and \
              board.get_cell(r_forward, c_forward) == player:
            count += 1
            r_forward += dr
            c_forward += dc
            
        # Backward direction check
        r_backward = row - dr
        c_backward = col - dc
        while board.in_bounds(r_backward, c_backward) and \
              board.get_cell(r_backward, c_backward) == player:
            count += 1
            r_backward -= dr
            c_backward -= dc
            
        # If we found at least 5 markers in a row, return true
        if count >= 5:
            return True
            
    return False