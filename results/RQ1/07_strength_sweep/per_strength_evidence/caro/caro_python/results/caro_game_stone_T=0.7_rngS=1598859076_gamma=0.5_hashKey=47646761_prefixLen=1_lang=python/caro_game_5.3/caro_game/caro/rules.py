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
    
    A win occurs when there are five or more contiguous stones of the same
    player in any of the four principal directions: horizontal, vertical,
    and two diagonals.
    
    Args:
        board: The game board to check.
        row: The row index of the most recently placed stone.
        col: The column index of the most recently placed stone.
        player: The player whose stone was placed.
        
    Returns:
        True if the player has五 or more contiguous stones in any direction,
        False otherwise.
        
    Note:
        This function assumes the cell at (row, col) has already been
        set to the player's stone. It only checks if this placement
        forms a winning configuration.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (1, -1)   # diagonal down-left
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
            
        # If we found five or more stones in a row, the player has won
        if count >= 5:
            return True
            
    return False