"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the new stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board object representing the game state.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the new stone.

    Returns:
        True if there are five or more consecutive stones of the same player
        in any of the four directions; False otherwise.

    Note:
        This function assumes that (row, col) is a valid position on the board
        that has just been occupied by 'player'.
    """
    # Direction vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Start count at 1 because the new stone itself counts
        
        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we have 5 or more stones in this direction, we have a win
        if count >= 5:
            return True
    
    return False