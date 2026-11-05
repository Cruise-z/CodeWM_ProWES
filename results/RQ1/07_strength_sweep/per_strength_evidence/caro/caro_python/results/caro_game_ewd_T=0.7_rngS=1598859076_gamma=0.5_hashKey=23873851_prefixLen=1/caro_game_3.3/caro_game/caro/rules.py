"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has achieved
five or more connected stones in a row (horizontally, vertically, or diagonally)
after making a move.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """Check if placing a stone at (row, col) creates a line of five or more stones.

    This function checks all four principal directions from the newly placed stone:
    horizontal, vertical, diagonal-down-right, and diagonal-up-right.
    It counts the stones including the newly placed one, returning True if
    the count reaches five or more in any direction.

    Args:
        board: The game board to analyze.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if the player has five or more stones in a line through the
        newly placed position; False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone itself
        
        # Count in positive direction (forward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in negative direction (backward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in a line, return True
        if count >= 5:
            return True
            
    return False