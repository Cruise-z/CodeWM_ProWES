"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines all four principal directions from the newly placed stone:
    horizontal, vertical, diagonal down-right, and diagonal up-right.

    Args:
        board: The game board instance.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are five or more consecutive stones belonging to the same player
        in any of the four directions, False otherwise.
    """
    # Define the four directions to check: (row_delta, col_delta)
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in the positive direction (starting from the placed stone)
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) 
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
        
        # Count in the negative direction (backwards from the placed stone)
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) 
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
        
        # If we have 5 or more consecutive stones, we have a win
        if count >= 5:
            return True
    
    return False