"""
Pure rule implementations for the Caro game.

This module contains the rule functions that implement the game logic
for determining if a player has won by getting five or more stones
in a row in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """
    Determine if placing a stone at the specified position results in a win.

    This function checks if the player has formed a continuous line of
    five or more stones in any of the four principal directions:
    horizontal, vertical, diagonal down-right, and diagonal up-right.

    Args:
        board: The game board to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if the player has formed a continuous line of at least five stones,
        False otherwise.
    """
    # Define the four principal directions: 
    # (row_delta, col_delta) for horizontal, vertical, diagonal down-right, and diagonal up-right
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for dr, dc in directions:
        count = 1  # Count the new stone itself
        
        # Count in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in a row, return True
        if count >= 5:
            return True
            
    return False