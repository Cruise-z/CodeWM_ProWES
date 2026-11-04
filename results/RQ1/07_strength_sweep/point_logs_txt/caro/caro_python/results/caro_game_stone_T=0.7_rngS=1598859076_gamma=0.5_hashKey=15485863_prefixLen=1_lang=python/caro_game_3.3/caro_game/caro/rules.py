"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to see if there's a continuous
    line of the same player's stones that is at least 5 long, inclusive of the
    newly placed stone.

    Args:
        board: The game board instance.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone was just placed.

    Returns:
        True if a continuous line of 5 or more stones exists in any direction,
        False otherwise.
    """
    # Define the four directions: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (1, -1))
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
        
        # Count in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we have 5 or more stones in a line, we have a win
        if count >= 5:
            return True
    
    return False