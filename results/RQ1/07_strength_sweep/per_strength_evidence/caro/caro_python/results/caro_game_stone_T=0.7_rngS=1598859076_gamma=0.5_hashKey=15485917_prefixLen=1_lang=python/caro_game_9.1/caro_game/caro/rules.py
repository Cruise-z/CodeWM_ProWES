"""Pure rules for determining game outcomes in the Caro game.

This module provides the core win detection logic without side effects.
"""

from typing import Tuple
from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    A win is defined as five or more consecutively positioned stones
    in a straight line (horizontal, vertical, or diagonal).

    Args:
        board: The current board state.
        row: The row index where the stone is to be placed.
        col: The column index where the stone is to be placed.
        player: The player placing the stone.

    Returns:
        True if a win condition is met (5+ stones in a straight line), False otherwise.
    """
    
    # Define the four directional vectors (right, down, down-right, down-left)
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    )
    
    # Check for five or more aligned stones in each direction
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly placed stone
        
        # Check in positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # Win condition: at least 5 stones in a straight line
        if count >= 5:
            return True
    
    return False