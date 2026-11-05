"""
Pure rule implementation for the Caro game.
This module provides the win detection logic without any side effects.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    This function checks all four principal directions: horizontal, vertical,
    diagonal down-right, and diagonal up-right. It counts stones including
    the one being placed at (row, col). Returns True if any direction has
    5 or more consecutive stones belonging to player.
    
    Args:
        board (Board): The game board to analyze.
        row (int): The row where the new stone is placed.
        col (int): The column where the new stone is placed.
        player (Player): The player who placed the stone.
        
    Returns:
        bool: True if the player has 5 or more consecutive stones in any direction,
              False otherwise.
    """
    # Direction vectors: (row delta, column delta)
    # Horizontal, Vertical, Diagonal Down-Right, Diagonal Up-Right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for d_row, d_col in directions:
        # Count stones in both directions from (row, col)
        count = 1  # Include current stone at (row, col)
        
        # Check forward direction
        current_row, current_col = row + d_row, col + d_col
        while (board.in_bounds(current_row, current_col) and
               board.get_cell(current_row, current_col) == player):
            count += 1
            current_row += d_row
            current_col += d_col
            
        # Check backward direction
        current_row, current_col = row - d_row, col - d_col
        while (board.in_bounds(current_row, current_col) and
               board.get_cell(current_row, current_col) == player):
            count += 1
            current_row -= d_row
            current_col -= d_col
            
        # If 5 or more stones in line, player wins
        if count >= 5:
            return True
            
    return False