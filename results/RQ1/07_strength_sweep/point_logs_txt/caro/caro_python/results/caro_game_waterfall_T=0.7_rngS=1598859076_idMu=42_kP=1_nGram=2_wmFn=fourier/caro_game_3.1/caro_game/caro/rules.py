"""Pure rules for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines all four principal directions from the given position
    to count how many contiguous stones belong to the same player, including the
    newly placed one.

    Args:
        board: The game board instance.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who just made the move.

    Returns:
        True if there are 5 or more contiguous stones belonging to player in
        any of the four directions (horizontal, vertical, diagonal-down-right,
        diagonal-up-right), False otherwise.
    """
    # Define the four directions to check: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, count consecutive stones including the current one
    for delta_row, delta_col in directions:
        count = 1  # Count the current stone
        
        # Check forward in the direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check backward in the opposite direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found at least 5 consecutive stones, return True
        if count >= 5:
            return True
            
    return False