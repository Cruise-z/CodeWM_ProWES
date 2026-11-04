"""Pure rule implementations for the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the newly placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), and diagonal up-right (-1,1).

    Args:
        board: The game board to analyze.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones of the same player in any
        of the four directions, False otherwise.

    Note:
        This function assumes the placement is valid (i.e., the cell is empty
        and within bounds). It only checks the lines extending from the placed stone.
    """
    # Define the four directional vectors: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, count consecutive stones including the newly placed one
    for d_row, d_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in the positive direction
        r, c = row + d_row, col + d_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += d_row
            c += d_col
        
        # Check in the negative direction
        r, c = row - d_row, col - d_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= d_row
            c -= d_col
        
        # If we found 5 or more stones in this direction, return True
        if count >= 5:
            return True
    
    # No winning line found in any direction
    return False