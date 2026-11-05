"""Pure rules for determining game outcomes in the Caro game.

This module provides the core win detection logic without side effects.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    This checks all four cardinal directions (horizontal, vertical, and two diagonals)
    for a sequence of five or more consecutively placed stones by the same player,
    counting the newly added stone.

    Args:
        board: The board to examine.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player placing the stone.

    Returns:
        True if a sequence of five or more exists in any direction, False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down, diagonal-up
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Right (horizontal)
        (1, 0),   # Down (vertical)
        (1, 1),   # Lower right (diagonal)
        (-1, 1)   # Upper right (anti-diagonal)
    )

    total_count = 0
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly added piece
                
        # Check in positive direction
        r, c = row + dr, col + dc
        while (board.in_bounds(r, c) and
               board.get_cell(r, c) == player):
            count += 1
            r += dr
            c += dc
            
        # Check in opposite direction
        r, c = row - dr, col - dc
        while (board.in_bounds(r, c) and
               board.get_cell(r, c) == player):
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False