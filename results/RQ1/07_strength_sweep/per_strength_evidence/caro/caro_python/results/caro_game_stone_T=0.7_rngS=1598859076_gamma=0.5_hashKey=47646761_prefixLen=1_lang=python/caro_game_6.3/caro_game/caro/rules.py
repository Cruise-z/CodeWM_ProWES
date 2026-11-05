"""
Pure rule definitions for the Caro game implementation.

This module contains the logic for determining if a player has won
by placing a stone that creates five or more contiguous stones
in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone at (row, col) results in a win condition.

    This function checks if the player has formed a continuous line of
    five or more stones in any of the four principal directions:
    horizontal, vertical, diagonal down-right, and diagonal up-right.
    
    The check counts include the newly placed stone, so a winning formation
    requires exactly 5 stones in a row (including the latest placement).

    Args:
        board: The game board to evaluate.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the new stone.

    Returns:
        True if the player has 5 or more contiguous stones in any direction,
        False otherwise.

    Note:
        This function assumes that (row, col) is valid and occupied by the player.
        It only checks for contiguous lines starting from that position.
        It does not perform any bounds or validity checks itself.
    """
    # Define the four principal directional offsets
    directions = [
        (0, 1),   # Horizontal (left-to-right)
        (1, 0),   # Vertical (top-to-bottom)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count how many contiguous stones of the same player exist
    # (including the current one) in the forward and backward directions
    for dr, dc in directions:
        # Count in the forward direction (including the current stone)
        count = 1  # Start with 1 for current stone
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
            
        # If we found 5 or more stones in a row, return True
        if count >= 5:
            return True
            
    return False