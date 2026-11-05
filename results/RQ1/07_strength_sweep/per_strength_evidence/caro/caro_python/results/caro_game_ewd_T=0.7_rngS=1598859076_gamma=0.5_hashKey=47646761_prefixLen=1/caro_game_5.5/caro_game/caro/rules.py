"""
Pure rules implementation for the Caro game.

This module contains the rule functions that implement core gameplay logic
such as detecting winning conditions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line of 5 or more stones.

    This function checks all four principal directions (horizontal, vertical, 
    and two diagonals) from the specified position to count how many consecutive 
    stones belonging to the same player exist, including the newly placed one.
    
    Args:
        board: The game board to evaluate.
        row: The row index of the most recently placed stone.
        col: The column index of the most recently placed stone.
        player: The player whose stone was placed.
        
    Returns:
        True if the player has 5 or more stones in a continuous line in 
        any direction after placing the stone, False otherwise.
    """
    # Define the four principal directional offsets: 
    # (row_offset, col_offset) representing horizontal, vertical, and two diagonals
    directions = [
        (0, 1),   # Horizontal (→)
        (1, 0),   # Vertical (↓)
        (1, 1),   # Diagonal down-right (↘)
        (-1, 1)   # Diagonal up-right (↗)
    ]
    
    # For each direction, count how many consecutive stones belong to 'player'
    for dr, dc in directions:
        # Count stones in the forward direction starting at (row, col)      
        count = 1
        # Forward direction check  
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r + dr, c + dc
            
        # Backward direction check 
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r - dr, c - dc
            
        # If we found five or more stones in a continuous line, return early 
        if count >= 5:
            return True
            
    return False