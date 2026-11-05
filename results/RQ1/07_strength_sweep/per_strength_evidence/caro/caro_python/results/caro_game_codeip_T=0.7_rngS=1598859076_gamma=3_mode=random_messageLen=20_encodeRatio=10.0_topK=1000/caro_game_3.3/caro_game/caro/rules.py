"""Pure win detection rules for the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    Args:
        board: The board instance to check.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones of the same player
        in any of the four directions, False otherwise.

    Note:
        This function assumes the placement at (row, col) is valid and
        that the cell contains the player's stone.
        It only reads from the board and does not perform any mutations.
    """
    # Define the four directional vectors
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    )
    
    # For each direction, count how many consecutive stones
    # (including the new stone) we have in that line
    for delta_row, delta_col in directions:
        count = 1  # Start with 1 to account for the new stone
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found 5 or more stones, return True immediately
        if count >= 5:
            return True
            
    return False