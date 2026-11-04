"""
Pure rule definitions for the Caro game implementation.

This module contains the logic for determining if a player has formed
a winning sequence (five or more stones in a row) after placing a stone
on the board. The functions in this module are pure and have no side effects.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning sequence.

    This function checks all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to see if there are five
    or more contiguous stones belonging to the same player, including the
    stone just placed.

    Args:
        board: The game board to evaluate
        row: The zero-based row index of the new stone
        col: The zero-based column index of the new stone
        player: The player placing the stone

    Returns:
        True if the player has formed a winning sequence (five or more stones),
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal (down-right)
        (1, -1),  # Diagonal (down-left)
    ]
    
    # For each direction, count how many stones belong to this player,
    # extending from (row, col) in both directions (positive and negative)
    for dr, dc in directions:
        # Count stones in the forward direction (+dr, +dc)
        count = 1  # Start with the current stone
        for i in range(1, 5):  # Look up to 4 additional stones in this direction
            r = row + i * dr
            c = col + i * dc
            if board.in_bounds(r, c) and board.get_cell(r, c) == player:
                count += 1
            else:
                break  # Reached the end or a different player
        
        # Count stones in the backward direction (-dr, -dc)
        for i in range(1, 5):  # Look up to 4 additional stones in this direction
            r = row - i * dr
            c = col - i * dc
            if board.in_bounds(r, c) and board.get_cell(r, c) == player:
                count += 1
            else:
                break  # Reached the end or a different player
        
        # If we found five or more stones in a row, it's a win
        if count >= 5:
            return True
    
    return False