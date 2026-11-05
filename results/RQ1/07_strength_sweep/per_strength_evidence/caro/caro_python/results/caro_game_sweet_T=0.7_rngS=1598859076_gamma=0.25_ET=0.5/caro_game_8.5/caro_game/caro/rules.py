"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the board in four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). For each direction, it counts the
    number of consecutive stones including the newly placed one.

    Args:
        board: The board state to analyze.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any direction;
        False otherwise.

    Note:
        This function assumes the placement is valid (no overflow,
        cell is empty on board).
    """
    # Four directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for d_row, d_col in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction
        r, c = row + d_row, col + d_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += d_row
            c += d_col
            
        # Check in negative direction
        r, c = row - d_row, col - d_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= d_row
            c -= d_col
            
        if count >= 5:
            return True
            
    return False