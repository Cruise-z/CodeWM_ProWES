"""
Win detection rules for the Caro game.
This module provides the pure function for detecting if a move results in a win.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Check if placing a player at (row, col) creates a line of 5 or more stones
    in any of the four principal directions: horizontal, vertical, diagonal
    down-right, and diagonal up-right.
    
    Args:
        board: The game board state.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.
        
    Returns:
        True if a line of 5 or more stones exists connecting the newly placed
        stone in any direction, otherwise False.
    """
    # Four directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for dx, dy in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction
        x, y = row + dx, col + dy
        while board.in_bounds(x, y) and board.get_cell(x, y) == player:
            count += 1
            x += dx
            y += dy
            
        # Check in negative direction
        x, y = row - dx, col - dy
        while board.in_bounds(x, y) and board.get_cell(x, y) == player:
            count += 1
            x -= dx
            y -= dy
            
        if count >= 5:
            return True
    
    return False