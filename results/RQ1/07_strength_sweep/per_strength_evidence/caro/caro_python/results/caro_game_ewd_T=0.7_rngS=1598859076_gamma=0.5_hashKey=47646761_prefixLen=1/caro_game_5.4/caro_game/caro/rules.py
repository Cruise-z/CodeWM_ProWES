"""
Pure rules implementation for the Caro game.

This module contains the rule functions that implement the win condition
for the Caro game without side effects or dependencies on the game engine.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """
    Determine if placing a stone of the specified player at the given position 
    would create five or more contiguous stones in any of the four principal directions.

    This function is pure and side-effect free - it only reads the board and
    calculates based on the new placement.

    Args:
        board: The board to evaluate.
        row: The row index of the new stone placement.
        col: The column index of the new stone placement.
        player: The player whose stone is being placed.

    Returns:
        True if placing the player's stone at (row, col) results in a continuous 
        line of at least five stones in any direction (horizontal, vertical, 
        diagonal down-right, or diagonal up-right), False otherwise.
    """
    # Define the four principal directions: 
    # (row_delta, col_delta) representing movement in each direction
    directions = [
        (0, 1),   # Horizontal (→)
        (1, 0),   # Vertical (↓)
        (1, 1),   # Diagonal down-right (↘)
        (-1, 1),  # Diagonal up-right (↗)
    ]

    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        count = 1  # Start with the new stone being placed
        
        # Count stones in the forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count stones in the backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found at least 5 stones in a row, return True
        if count >= 5:
            return True
            
    return False