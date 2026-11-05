"""Pure rule implementations for the Caro game.

This module provides the core win detection logic implemented as pure functions
that do not mutate game state. These functions can be tested independently
and are used by the game engine for determining game outcomes.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detects if placing player at (row, col) creates a line of five or more stones.

    Checks all four principal directions: horizontal, vertical, diagonal-down-right,
    and diagonal-up-right. Counts include the newly placed stone at (row, col).

    Args:
        board: The board to examine.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who just placed the stone.

    Returns:
        True if a line of five or more (inclusive of the newly placed stone)
        exists in any of the four checked directions, otherwise False.
    """
    if not board.in_bounds(row, col):
        return False
    
    if board.get_cell(row, col) != player:
        return False

    # Define the four directional vectors: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    ]

    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone
        
        # Check positive direction (from the placed stone outward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check negative direction (from the placed stone outward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False