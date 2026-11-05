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
    
    A win occurs when there are five or more contiguous stones of the same
    player in a straight line (horizontally, vertically, or diagonally).
    This check considers the new stone as the most recently placed one,
    and counts in four principal directions:
      - Horizontal (left and right)
      - Vertical (up and down)
      - Diagonal down-right (bottom-left to top-right)
      - Diagonal up-right (top-left to bottom-right)
    
    This function is pure and side-effect free - it only looks at the board
    state and determines if a winning configuration exists.
    
    Args:
        board: The game board to evaluate
        row: The row index of the most recently placed stone
        col: The column index of the most recently placed stone
        player: The player whose stone was placed
        
    Returns:
        True if this placement creates five or more contiguous stones in 
        any principal direction, False otherwise
    """
    # Define the four principal directional offsets
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]
    
    # For each direction, count how many stones of the same player exist
    # in a straight line extending from (row, col) in both directions
    for dr, dc in directions:
        # Count stones in the forward direction
        count = 1  # Include the current stone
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
            
        # If we found five or more stones in a straight line, it's a win
        if count >= 5:
            return True
            
    return False