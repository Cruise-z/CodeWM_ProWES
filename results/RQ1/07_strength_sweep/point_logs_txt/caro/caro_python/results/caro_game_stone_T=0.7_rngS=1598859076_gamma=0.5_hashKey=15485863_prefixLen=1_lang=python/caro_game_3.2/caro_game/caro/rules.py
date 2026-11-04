"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the given position to see if there's a continuous
    line of the specified player's stones that includes the newly placed one.

    Args:
        board: The game board instance.
        row: The row coordinate where the move was made.
        col: The column coordinate where the move was made.
        player: The player who made the move.

    Returns:
        True if there are 5 or more contiguous stones belonging to the player
        in any of the four directions, including the newly placed stone.
        False otherwise.
    """
    # Define the four directions: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (1, -1))
    
    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone
        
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
        
        # If we have 5 or more stones in this direction, we have a win
        if count >= 5:
            return True
    
    return False