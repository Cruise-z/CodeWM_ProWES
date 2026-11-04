"""Pure rules for Caro game win detection.

This module contains the implementation of the win detection rule for the Caro game.
It provides a function to determine if placing a player's stone at a given position
creates a line of five or more stones in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """Detect if placing player at (row, col) creates a line of 5+ stones.

    Checks all four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right. For each direction, counts the contiguous stones including
    the newly placed one. Returns True if any direction contains 5 or more stones.

    Args:
        board: The game board to analyze.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if the placed stone completes a line of 5 or more stones in any direction,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Count in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found 5 or more stones in this direction, return True
        if count >= 5:
            return True
            
    return False