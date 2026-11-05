"""
Pure rule definitions for the Caro game.

This module contains the primary game rule: win detection.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: "Board",
    row: int,
    col: int,
    player: "Player"
) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning sequence.

    A win occurs when there are five or more stones of the same type
    in a continuous sequence in any of the four principal directions:
    horizontal, vertical, diagonal down-right, and diagonal up-right.

    This function assumes the cell at (row, col) is valid and vacant,
    and represents the most recently placed stone.

    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the most recently placed stone.
        col: The zero-based column index of the most recently placed stone.
        player: The player whose stone is being placed.

    Returns:
        True if the player has Five or More stones in a continuous
        sequence through the specified position, False otherwise.
    """
    # Define the four principal directional offsets
    directions = [
        (0, 1),   # Horizontal (left-to-right)
        (1, 0),   # Vertical (top-to-bottom)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive same-colored stones
    # (including the current one) in both directions
    for dr, dc in directions:
        count = 1  # Start with the current stone
        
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
            
        # If we found five or more in a row, the player has won
        if count >= 5:
            return True
            
    return False