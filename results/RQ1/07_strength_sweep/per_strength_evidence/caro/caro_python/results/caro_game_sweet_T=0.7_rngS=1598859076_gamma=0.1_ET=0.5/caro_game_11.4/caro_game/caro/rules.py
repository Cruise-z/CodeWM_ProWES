"""Pure rules for the Caro game including win detection."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board state.
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.

    Returns:
        True if placing the player at (row, col) results in a line 
        of 5 or more stones in any of the four directions, False otherwise.
    """
    # Define the fourDirections to check (horizontal, vertical, diagonal down-right, diagonal up-right)
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for row_dir, col_dir in directions:
        count = 1  # Count the newly placed stone
        
        # Check in forward direction
        r, c = row + row_dir, col + col_dir
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += row_dir
            c += col_dir
            
        # Check in backward direction
        r, c = row - row_dir, col - col_dir
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= row_dir
            c -= col_dir
            
        # If we found 5 or more tokens in a line, report win
        if count >= 5:
            return True
            
    return False