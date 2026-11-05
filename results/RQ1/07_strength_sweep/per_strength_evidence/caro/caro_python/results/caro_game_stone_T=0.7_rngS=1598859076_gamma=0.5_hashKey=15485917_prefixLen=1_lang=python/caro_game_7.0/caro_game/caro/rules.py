"""Pure rule implementations for the Caro game.

This module implements the core winning condition logic for the Caro game,
determining if a move constitutes a win by creating a line of five or more stones
in any of the four cardinal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    A win is defined as five or more consecutive stones in a straight line
    in any of the four cardinal directions: horizontal, vertical, diagonal
    down-right, or diagonal up-right. The check includes the newly placed stone.

    Args:
        board: The board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who just placed the stone.

    Returns:
        True if a win condition is met (5+ stones in a line), False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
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
            
        # Win condition: at least 5 stones in a line
        if count >= 5:
            return True
    
    return False