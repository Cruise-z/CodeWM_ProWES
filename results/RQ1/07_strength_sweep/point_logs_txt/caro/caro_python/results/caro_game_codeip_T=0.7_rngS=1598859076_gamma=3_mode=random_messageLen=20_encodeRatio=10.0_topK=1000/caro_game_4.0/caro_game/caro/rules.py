"""Pure win detection rules for the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board object to analyze.
        row: The row index where the move is placed.
        col: The column index where the move is placed.
        player: The player who placed the move.

    Returns:
        True if there are 5 or more consecutive stones of player in any of
        the four directions; False otherwise.

    Note:
        This function assumes that (row, col) is already confirmed to be
        valid and empty by the caller (e.g., in CaroGame.move).
    """
    # Direction vectors: horizontal, vertical, diagonal down-right, diagonal up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Start counting at the new stone
        
        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r, c = r + delta_row, c + delta_col
        
        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r, c = r - delta_row, c - delta_col
        
        # If we have 5 or more stones (count includes the new stone)
        if count >= 5:
            return True
    
    return False