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
    player in any of the four principal directions: horizontal, vertical, 
    and two diagonals.
    
    This is a pure function - it does not mutate state and relies solely
    on the board and player provided as arguments.
    
    Args:
        board: The board to check
        row: The zero-based row index of the new stone
        col: The zero-based column index of the new stone
        player: The player placing the new stone
    
    Returns:
        True if the new stone creates five or more contiguous stones in 
        any direction, False otherwise
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal (→)
        (1, 0),   # Vertical (↓)
        (1, 1),   # Diagonal down-right (↘)
        (1, -1)   # Diagonal down-left (↙)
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
            
        # If we found five or more stones in a row, we have a winner
        if count >= 5:
            return True
            
    return False