"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    Args:
        board: The board to evaluate.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who just placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise.
    """
    # Define the four directional vectors to check
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal
        (1, 0),   # vertical
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    )

    # Check each direction
    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we have 5 or more in a line, return True
        if count >= 5:
            return True
    
    return False