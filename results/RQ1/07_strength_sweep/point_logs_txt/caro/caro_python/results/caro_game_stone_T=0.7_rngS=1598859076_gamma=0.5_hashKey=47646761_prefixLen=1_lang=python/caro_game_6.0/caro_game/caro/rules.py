"""
Pure rule definitions for the Caro game.

This module contains the rule functions that implement core game mechanics
such as detecting winning conditions. All functions are pure and have no
side effects.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.
    
    A winning line is defined as a continuous sequence of at least 5 stones
    in a straight line (horizontal, vertical, or diagonal) that includes
    the newly placed stone.
    
    This function checks all four principal directions: 
    - Horizontal (left-to-right)
    - Vertical (top-to-bottom)  
    - Diagonal down-right (top-left to bottom-right)
    - Diagonal up-right (bottom-left to top-right)
    
    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the new stone.
        col: The zero-based column index of the new stone.
        player: The player whose stone is being placed.
        
    Returns:
        bool: True if the new stone creates a winning sequence (5 or more),
              False otherwise.
    """
    # Define the four principal directional offsets
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        # Count stones in the forward direction
        count = 1  # Start with 1 for the new stone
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
            
        # If we found at least 5 stones in this direction, it's a win
        if count >= 5:
            return True
            
    return False