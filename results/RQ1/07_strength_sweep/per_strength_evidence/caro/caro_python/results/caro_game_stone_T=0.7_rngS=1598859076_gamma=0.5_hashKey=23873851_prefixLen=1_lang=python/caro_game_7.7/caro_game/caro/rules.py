"""Pure rules for win detection in Caro games."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, diagonal
    down-right, and diagonal up-right. The count includes the newly placed
    stone at (row, col).

    Args:
        board: The game board to analyze.
        row: The row position where the player moved.
        col: The column position where the player moved.
        player: The player whose stone was placed.

    Returns:
        True if a line of 5 or more stones is formed, False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player.value
        ):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player.value
        ):
            count += 1
            r -= delta_row
            c -= delta_col
        
        if count >= 5:
            return True
    
    return False