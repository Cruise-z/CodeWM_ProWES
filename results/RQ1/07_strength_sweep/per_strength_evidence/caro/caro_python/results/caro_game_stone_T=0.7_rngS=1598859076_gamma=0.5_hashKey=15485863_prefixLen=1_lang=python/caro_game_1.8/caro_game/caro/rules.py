"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal,
    vertical, diagonal down-right, diagonal up-right) to see if there's
    a continuous line of the specified player's stones that includes the
    newly placed stone.

    Args:
        board: The game board to evaluate.
        row: The row coordinate where the stone was placed.
        col: The column coordinate where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if there are 5 or more consecutive stones of the same player
        in any of the four directions, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    )

    # For each direction, count consecutive stones including the new one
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
        
        # If we found 5 or more stones in a row, return True
        if count >= 5:
            return True
    
    return False