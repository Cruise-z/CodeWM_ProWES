"""Pure rules for determining game outcomes in the Caro game.

This module provides the core win detection logic without side effects.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    This checks all four cardinal directions (horizontal, vertical, and two diagonals)
    for a sequence of five or more stones including the newly placed one.

    Args:
        board: The current board state.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player (Player.X or Player.O) who just made the move.

    Returns:
        True if a win condition is met (5+ stones in a row), False otherwise.
    """
    
    # Define the four directional vectors: horizontal, vertical, diagonal-down, diagonal-up
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal bottom-right
        (-1, 1)   # diagonal top-right
    )
    
    # Check each direction
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly placed stone
        
        # Check forward in this direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check backward in this direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # Win condition: at least 5 stones in a sequence
        if count >= 5:
            return True
    
    return False