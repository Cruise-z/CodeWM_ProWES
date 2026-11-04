"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function evaluates all four principal directions from the newly placed stone
    to count how many consecutive stones of the same player exist, including the new one.
    The directions checked are:
    - Horizontal (left and right)
    - Vertical (up and down)
    - Diagonal down-right
    - Diagonal up-right

    Args:
        board: The game board to evaluate.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if there are five or more consecutive stones of the same player
        in any direction including the new stone; otherwise, False.
    """
    # Define the four principal directions: horizontal, vertical, diagonal down-right, diagonal up-right
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        count = 1  # Start with the new stone
        
        # Count stones in the forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count stones in the backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found at least 5 stones in this direction, return True
        if count >= 5:
            return True
            
    return False