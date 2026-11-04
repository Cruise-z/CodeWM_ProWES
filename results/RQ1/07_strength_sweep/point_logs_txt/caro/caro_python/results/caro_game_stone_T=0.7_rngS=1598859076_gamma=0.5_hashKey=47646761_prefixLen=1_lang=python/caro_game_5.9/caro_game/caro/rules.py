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
    
    A winning line is defined as a continuous sequence of at least five stones
    in a straight line (horizontally, vertically, or diagonally) that includes
    the newly placed stone.
    
    This function scans in four principal directions:
      - Horizontal (left and right)
      - Vertical (up and down)
      - Diagonal down-right (bottom-left to top-right)
      - Diagonal up-right (top-left to bottom-right)
      
    Args:
        board (Board): The game board to evaluate.
        row (int): The zero-based row index of the new stone.
        col (int): The zero-based column index of the new stone.
        player (Player): The player placing the stone.
        
    Returns:
        bool: True if placing the stone creates five or more in a row,
              False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    # Define four directional offsets: horizontal, vertical, diagonal down-right, diagonal up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for dr, dc in directions:
        # Count stones in this direction (including the new one)
        count = 1  # Start with 1 for the new stone
          
        # Scan in forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Scan in reverse direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found at least 5 stones in a row, it's a win
        if count >= 5:
            return True
            
    return False