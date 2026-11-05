"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) to count how many consecutive stones
    belonging to the same player exist, including the newly placed stone.

    Args:
        board: The game board to analyze.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones belonging to the player
        in any of the four principal directions, False otherwise.
    """
    # Define the four principal directions: (row_delta, col_delta)
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    )

    # For each direction, we need to count in both positive and negative 
    # directions from the placed stone.
    for d_row, d_col in directions:
        count = 1  # Start counting with the placed stone itself
        
        # Count in the positive direction: (row + i*d_row, col + i*d_col)
        for i in range(1, 5):  # Check up to 4 positions in each direction
            new_row = row + i * d_row
            new_col = col + i * d_col
            
            # Break if out of bounds or not occupied by the same player
            if not board.in_bounds(new_row, new_col) or \
               board.get_cell(new_row, new_col) != player:
                break
            count += 1
        
        # Count in the negative direction: (row - i*d_row, col - i*d_col)
        for i in range(1, 5):  # Check up to 4 positions in each direction
            new_row = row - i * d_row
            new_col = col - i * d_col
            
            # Break if out of bounds or not occupied by the same player
            if not board.in_bounds(new_row, new_col) or \
               board.get_cell(new_row, new_col) != player:
                break
            count += 1
        
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
    
    # No winning line found in any direction
    return False