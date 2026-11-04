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
    Determine if placing a stone at (row, col) results in a win.
    
    This function checks if the most recently placed stone creates
    a continuous line of at least 5 stones in any of the four principal
    directions: horizontal, vertical, diagonal down-right, and diagonal up-right.
    
    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the most recently placed stone.
        col: The zero-based column index of the most recently placed stone.
        player: The player whose stone was placed.
        
    Returns:
        bool: True if placement creates five or more contiguous stones in
              any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the current one
    for dr, dc in directions:
        # Count stones in the forward direction
        count = 1  # Count the current stone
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
            
        # If we found five or more stones in a line, return True
        if count >= 5:
            return True
            
    return False