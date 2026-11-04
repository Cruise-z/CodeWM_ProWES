"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal, vertical,
    and two diagonals, counting the number of consecutive stones including the
    newly placed one at (row, col).

    Args:
        board: The game board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are five or more consecutive stones in any direction,
        False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    )

    # For each direction, check both forward and backward
    for dr, dc in directions:
        count = 1  # Start counting with the placed stone itself
        
        # Check in the positive direction (forward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction (backward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we have 5 or more stones in a line, we've won!
        if count >= 5:
            return True
            
    return False