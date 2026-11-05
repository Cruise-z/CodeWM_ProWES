"""Pure rules for the Caro game.

This module implements the core winning condition logic:
checking if a move creates five or more continuous stones in a line
in any of the four principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    A win is defined as five or more continuous stones in a line
    in any of four principal directions:
    horizontal (right), vertical (down), diagonal down-right, diagonal up-right.

    Args:
        board: The current boardstate.
        row: The row index where the stone is to be placed.
        col: The column index where the stone is to be placed.
        player: The player placing the stone.

    Returns:
        True if a win condition is met, False otherwise.
    """
    # Define the four directional vectors: (delta_row, delta_col)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Check positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False