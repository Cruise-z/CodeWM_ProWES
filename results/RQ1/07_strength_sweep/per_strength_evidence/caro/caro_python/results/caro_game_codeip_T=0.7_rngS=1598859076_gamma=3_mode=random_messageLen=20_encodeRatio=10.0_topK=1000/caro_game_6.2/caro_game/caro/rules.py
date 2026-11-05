"""Pure rules implementation for the Caro game."""

from typing import Protocol
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board object.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who just placed the stone.

    Returns:
        True if there are 5 or more consecutive stones (including the new one)
        in any of the four directions; false otherwise.

    Note:
        This function assumes that (row, col) is valid and empty on the board
        before calling this function. The board itself is only read from,
        never modified.
    """
    # Direction vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Include current cell
        
        # Check positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r, c = r + delta_row, c + delta_col
        
        # Check negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r, c = r - delta_row, c - delta_col
        
        # If we have 5 or more stones, we win!
        if count >= 5:
            return True
    
    return False