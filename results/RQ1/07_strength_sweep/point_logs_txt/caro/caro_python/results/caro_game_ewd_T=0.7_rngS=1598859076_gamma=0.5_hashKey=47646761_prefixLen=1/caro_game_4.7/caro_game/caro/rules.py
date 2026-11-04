"""
Pure rule definitions for the Caro game implementation.

This module contains the core game rule logic, specifically the
implementation of the win condition checking function 'has_five_or_more'.
This function is used to determine if a player has formed a continuous
line of at least five stones in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.
    
    This function checks all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to see if there are
    five or more contiguous stones of the same player, including the new one.
    
    Args:
        board: The game board to check against
        row: The row index of the most recently placed stone
        col: The column index of the most recently placed stone
        player: The player whose stone was placed
        
    Returns:
        True if the player has at least 5 stones in a continuous line in
        any direction including the new stone; False otherwise
        
    Note:
        This function assumes the new stone is valid to place at (row, col),
        and does not perform any bounds or occupancy checks. The caller
        should have already validated that (row, col) is within board bounds
        and unoccupied before calling this function.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal (down-right)
        (1, -1),  # Diagonal (down-left)
    ]
    
    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        # Count stones in the forward direction
        count = 1  # Start with the new stone
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count stones in the backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found at least 5 stones in a line, return True
        if count >= 5:
            return True
            
    return False