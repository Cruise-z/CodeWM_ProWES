"""
Pure rule definitions for the Caro (Gomoku) game.

This module contains the logic for determining if a player has won
by placing a stone that creates five or more contiguous stones in a row
in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning pattern.
    
    This function checks all four principal directions (horizontal, vertical,
    and two diagonals) from the specified position to count how many contiguous
    stones of the same player exist, including the newly placed one.
    
    A win condition is met when there are five or more contiguous stones in a row.
    
    Args:
        board: The game board to evaluate
        row: The zero-based row index of the newly placed stone
        col: The zero-based column index of the newly placed stone
        player: The player whose stone was placed
        
    Returns:
        bool: True if the player has五 or more contiguous stones in a row
              in any direction, False otherwise
        
    Note:
        This function assumes the cell at (row, col) is occupied by the specified player
        and does not perform any validation checks. It's intended to be called
        after confirming the validity of the move.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        # Count stones in the forward direction
        count_forward = 1  # Start with the new stone
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count_forward += 1
            r += dr
            c += dc
            
        # Count stones in the backward direction
        count_backward = 0
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count_backward += 1
            r -= dr
            c -= dc
            
        # Total count including the new stone
        total_count = count_forward + count_backward
        
        # If we found five or more stones in a row, the player has won
        if total_count >= 5:
            return True
            
    return False