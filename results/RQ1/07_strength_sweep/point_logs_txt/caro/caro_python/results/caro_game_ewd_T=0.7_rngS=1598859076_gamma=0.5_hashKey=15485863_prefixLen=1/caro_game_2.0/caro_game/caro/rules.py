"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines all four principal directions from the newly placed stone:
    horizontal, vertical, diagonal down-right, and diagonal up-right. It counts the
    number of consecutive stones belonging to the same player including the newly placed one.

    Args:
        board: The game board instance.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if there are five or more consecutive stones belonging to the player
        in any of the four directions, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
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