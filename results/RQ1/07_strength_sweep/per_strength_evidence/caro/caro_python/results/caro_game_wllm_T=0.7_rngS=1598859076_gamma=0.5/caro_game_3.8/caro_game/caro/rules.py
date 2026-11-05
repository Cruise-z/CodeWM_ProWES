"""Pure rules for the Caro game implementation."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at the given position creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the given position to see if there's a contiguous
    line of the specified player's stones that includes at least five stones,
    including the newly placed one.

    Args:
        board: The game board to examine.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any of the four directions,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (1, -1))

    for dr, dc in directions:
        count = 1  # Start with 1 to count the newly placed stone
        
        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False