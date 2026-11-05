"""
Pure rules for the Caro game implementation.

This module contains the core game logic for detecting if a move
results in a winning condition (five or more stones in a line).
"""

from typing import Tuple, List

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at the given position creates a line of 5+ stones.

    Checks all four principal directions: horizontal, vertical, diagonal
    down-right, and diagonal up-right. The count includes the newly placed
    stone.

    Args:
        board: The game board to analyze.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # Check each direction
    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone
        
        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we have 5 or more stones in a line
        if count >= 5:
            return True
    
    return False