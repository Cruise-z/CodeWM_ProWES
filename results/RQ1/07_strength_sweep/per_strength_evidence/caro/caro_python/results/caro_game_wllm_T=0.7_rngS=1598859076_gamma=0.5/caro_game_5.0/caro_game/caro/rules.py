"""
Pure rules for the Caro game implementation.

This module contains the core game logic for detecting if a move
results in a winning condition (five or more stones in a line).
"""

from typing import Tuple, List

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) results in a line of 5+ stones.

    Checks all four principal directions: horizontal, vertical, diagonal
    down-right, and diagonal up-right. The placement is included in the count.

    Args:
        board: The game board to analyze
        row: The row index where the stone is placed
        col: The column index where the stone is placed
        player: The player who placed the stone

    Returns:
        True if the placement creates a line of 5 or more stones, False otherwise
    """
    # Define the four principal directions: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # For each direction, we need to count how many consecutive stones belong to the same player,
    # including the newly placed one at (row, col)
    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone
        
        # Check in the positive direction (from (row, col) forward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction (from (row, col) backward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we have 5 or more stones in a line (including our new stone), it's a win
        if count >= 5:
            return True
    
    return False