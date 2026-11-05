"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to see if there are at least
    5 stones in a continuous line including the newly placed one.

    Args:
        board: The game board instance.
        row: The row coordinate where the stone was placed.
        col: The column coordinate where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones belonging to the player
        in any of the four directions, False otherwise.
    """
    # Define the four directions: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (1, -1))
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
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
            
        # If we found 5 or more stones in a row, we have a win
        if count >= 5:
            return True
            
    return False