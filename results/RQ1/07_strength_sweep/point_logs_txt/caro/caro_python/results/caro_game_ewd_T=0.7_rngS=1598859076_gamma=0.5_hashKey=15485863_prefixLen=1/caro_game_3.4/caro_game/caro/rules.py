"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) creates a line of five or more stones.

    Checks all four principal directions: horizontal, vertical, and two diagonals.
    The placement position is included in the count.

    Args:
        board: The game board to analyze.
        row: The row where the new stone is placed.
        col: The column where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are five or more contiguous stones belonging to player
        in any of the four directions, False otherwise.
    """
    # Define the four directions: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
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
            
        # If we have five or more stones in a row, we have a win
        if count >= 5:
            return True
            
    return False