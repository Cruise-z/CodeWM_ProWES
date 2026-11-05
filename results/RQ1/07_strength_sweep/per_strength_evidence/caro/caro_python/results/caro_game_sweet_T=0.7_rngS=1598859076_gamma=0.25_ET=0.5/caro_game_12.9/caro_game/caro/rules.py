"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the board in four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). For each direction, it counts the
    number of consecutive stones belong to the same player including
    the newly placed ones in the center position.  If any continuous
    line has count >= 5, returns True, otherwise False.

    Args:
        board: The game board state.
        row: The row index, relative to board grid origin.
        col: The column index, relative to board grid origin.
        player: The player to place its stone.

    Returns:
        True if a line of 5 or more stones appears centered at (row, col).
        False otherwise.
    """
    # Four directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for d_row, d_col in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction
        r, c = row + d_row, col + d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += d_row
            c += d_col
            
        # Check in negative direction
        r, c = row - d_row, col - d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= d_row
            c -= d_col
            
        if count >= 5:
            return True
            
    return False