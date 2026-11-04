"""Pure rules for win detection in Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    Checks all four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right. The count includes the newly placed stone.
    
    Args:
        board: The game board.
        row: Target row position.
        col: Target column position.
        player: Player who placed the stone at target position.
        
    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check forward direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check backward direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If 5 or more stones in a line, game is won
        if count >= 5:
            return True
    
    return False