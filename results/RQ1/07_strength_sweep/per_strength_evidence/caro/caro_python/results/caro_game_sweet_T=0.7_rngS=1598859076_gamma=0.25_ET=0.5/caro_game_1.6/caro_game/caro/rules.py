"""Pure rules for detecting wins in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions from the newly placed
    stone: horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts the number of consecutive stones including the newly placed one
    in each direction and returns True if any direction contains 5 or more.

    Args:
        board: The game board to analyze.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more stones in a line through (row, col),
        False otherwise.

    Note:
        This function assumes that (row, col) is already occupied by player
        and does not perform additional validity checks. It only checks if
        a winning condition is met.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False