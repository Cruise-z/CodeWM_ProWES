"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the board in four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). It counts the consecutive stones
    including the newly placed one to determine if a winning line exists.

    Args:
        board: The game board state.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player making the move.

    Returns:
        True if a line of five or more stones (including the new one)
        is formed in any of the four directions, False otherwise.
    """
    # Define the four search directions: horizonal, vertical, diagonal down-right, diagonal up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, we need to count consecutive stones both backward and forward
    for d_row, d_col in directions:
        count = 1  # Account for the newly placed stone
        
        # Check in the positive direction from the placed stone
        r, c = row + d_row, col + d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += d_row
            c += d_col
            
        # Check in the negative direction from the placed stone
        r, c = row - d_row, col - d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= d_row
            c -= d_col
            
        # If we found 5 or more consecutives, we have a win
        if count >= 5:
            return True
            
    return False