"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move creates a winning
condition in the Caro game, specifically checking for five or more stones
in a row in any of the four cardinal directions.
"""

from typing import List, Optional, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line of 5+.

    This function examines the board in four primary directions:
    - Horizontal (right)
    - Vertical (down)
    - Diagonal Down-Right (down-right)
    - Diagonal Up-Right (up-right)

    Args:
        board: The Board instance containing current state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the placement results in five or more stones in a line,
        False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False