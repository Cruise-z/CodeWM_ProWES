"""Pure rules implementation for Caro game win detection.

This module contains the logic for determining if a move creates a winning
condition in the Caro game. The rule is applied across four primary directions
with directional vectors (dr, dc) representing horizontal, vertical, and diagonal
directions.
"""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the board in four primary directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal Down-Right (1, 1)
    - Diagonal Up-Right (-1, 1)

    Args:
        board: The Board instance containing current state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any of the directions,
        False otherwise.
    """
    # Define the four directional vectors (dr, dc)
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False