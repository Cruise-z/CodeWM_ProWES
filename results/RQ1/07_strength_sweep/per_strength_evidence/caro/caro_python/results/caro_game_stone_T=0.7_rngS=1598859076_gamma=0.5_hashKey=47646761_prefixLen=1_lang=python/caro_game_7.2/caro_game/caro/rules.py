"""
Pure rule definitions for the Caro game.

This module contains the primary game rule: has_five_or_more,
which determines if a player has formed a winningline after placing a stone.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.

    A winning line contains five or more stones of the same player
    in a straight line (horizontally, vertically, or diagonally).

    This function evaluates all four principal directions from
    the just-placed stone and counts stones of the same player
    including the new one, returning True if any direction contains
    a continuous sequence of at least five stones.

    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the new stone.
        col: The zero-based column index of the new stone.
        player: The player placing the new stone.

    Returns:
        True if this move forms a winning sequence (5 or more stones),
        False if not.
    """
    # Define four principal directional offsets
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for dr, dc in directions:
        # Count stones in this direction
        count = 1  # Start with the new stone
        
        # Count forwards in this direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count backwards in this direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found a winning sequence, return early
        if count >= 5:
            return True
            
    return False