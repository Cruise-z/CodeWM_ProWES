"""
Win detection rules for the Caro game.

This module provides the primary game rule: has_five_or_more,
which determines whether a player has formed a winningline
of five or more stones after placing a stone at a given position.

Functions:
    has_five_or_more: Checks for a winning sequence in four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone of the specified player at the given position results in a win.
    
    A win occurs when there are five or more contiguous stones of the same player
    in a straight line along any of the four principal directions (horizontal, vertical,
    and two diagonals).
    
    This function assumes the cell at (row, col) is valid (within board bounds)
    and occupied by the specified player.
    
    Args:
        board: The game board to check.
        row: The zero-based row index of the cell where a stone is placed.
        col: The zero-based column index of the cell where a stone is placed.
        player: The player whose stone is placed.
        
    Returns:
        bool: True if this move resulted in a winning sequence (5+ stones in a straight line),
              False otherwise.
    """
    # Define the four principal directions: 
    # (row_delta, col_delta) representing movement in 4 directions 
    directions = [
        (0, 1),   # Horizontal (→) - Right
        (1, 0),   # Vertical (↓) - Down
        (1, 1),   # Diagonal (↗) - Down-right
        (-1, 1),  # Diagonal (↗) - Up-right
    ]
    
    # For each direction, count consecutive same-color stones including the new one.
    for dr, dc in directions:
        # Count stones in the forward direction starting at (row,col) 
        # (includes the new stone)
        count = 1
        # Forward direction check 
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Backward direction check 
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in a straight line, return early 
        if count >= 5:
            return True
            
    return False