"""
Pure rule definitions for the Caro game implementation.

This module contains the logic for determining if a player has won
by placing a stone that creates five or more contiguous stones in a row
in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning condition.

    This function checks all four principal directions (horizontal, vertical,
    and two diagonals) from the specified position to count how many contiguous
    stones belong to the same player, including the newly placed one.
    
    A win occurs if any direction has 5 or more contiguous stones of the same player.

    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the newest stone placement.
        col: The zero-based column index of the newest stone placement.
        player: The player whose stone was placed at (row, col).

    Returns:
        True if the player has 5 or more contiguous stones in any direction
        from (row, col), including the stone itself. Otherwise, False.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal (down-right)
        (1, -1),  # Diagonal (down-left)
    ]
    
    # For each direction, count contiguous stones including the new one
    for dr, dc in directions:
        # Count stones in forward direction
        count = 1  # Include the new stone
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count stones in reverse direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found at least 5 stones in a row, player has won
        if count >= 5:
            return True
            
    return False