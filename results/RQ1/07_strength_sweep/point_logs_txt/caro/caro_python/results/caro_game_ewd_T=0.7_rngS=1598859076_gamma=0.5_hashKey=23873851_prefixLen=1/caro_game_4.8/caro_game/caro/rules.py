"""Pure rules for win detection in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, diagonal
    down-right, and diagonal up-right.

    Args:
        board: The game board.
        row: The row index where the move was made.
        col: The column index where the move was made.
        player: The player who made the move.

    Returns:
        True if the move creates a line of 5 or more stones, False otherwise.
    """
    # Define the four directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, count consecutive stones including the newly placed one
    for dr, dc in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
        
        # Check backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
        
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
    
    return False