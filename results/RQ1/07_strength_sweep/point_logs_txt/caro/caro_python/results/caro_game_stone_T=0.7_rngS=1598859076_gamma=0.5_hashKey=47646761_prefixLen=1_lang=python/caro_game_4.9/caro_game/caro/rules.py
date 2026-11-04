"""
Pure rules implementation for the Caro game.

This module contains the rule functions that implement the win condition
for the Caro game. The primary rule is that a player wins by getting
five or more stones in a row in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """
    Determine if placing a stone at (row, col) results in a win.

    This function checks if the player has five or more stones in a row
    in any of the four principal directions (horizontal, vertical,
    and two diagonals) after placing a stone at the specified position.

    Args:
        board: The game board to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if the player has five or more stones in a row in any direction,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # horizontal
        (1, 0),   # vertical
        (1, 1),   # diagonal down-right
        (1, -1)   # diagonal down-left
    ]
    
    for dr, dc in directions:
        # Count stones in this direction
        count = 1  # Count the new stone itself
        
        # Count in the forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in the backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in a row, return True
        if count >= 5:
            return True
            
    return False