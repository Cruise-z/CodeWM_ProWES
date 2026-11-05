"""Pure rules implementation for the Caro game."""

from typing import Tuple

from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates five or more contiguous stones.

    This function examines four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    The count includes the newly placed stone.

    Args:
        board: The game board.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if there are five or more contiguous stones in any direction,
        False otherwise.
    """
    # Define the four principal directions: horizontal, vertical, diag-down-right, diag-up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for dr, dc in directions:
        count = 1  # Count the placed stone itself
        
        # Count in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more in a row, return early
        if count >= 5:
            return True
            
    return False