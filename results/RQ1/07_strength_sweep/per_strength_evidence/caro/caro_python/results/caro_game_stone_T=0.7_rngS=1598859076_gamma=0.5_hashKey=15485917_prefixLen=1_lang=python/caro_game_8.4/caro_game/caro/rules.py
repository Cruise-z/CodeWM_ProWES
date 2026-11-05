"""Pure rule implementations for the Caro game.

This module provides the core winning condition logic without side effects.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This considers four principal directions: horizontal, vertical, and two diagonals.
    The check includes the newly placed stone in the count.

    Args:
        board: The board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a连续 line of 5 or more stones (inclusive of the placed one) exists
        in any of the four cardinal or diagonal directions, False otherwise.
    """
    
    # Define the four directional vectors: horizontal, vertical, diagonal-down, diagonal-up
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone
        
        # Check in the positive direction
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False