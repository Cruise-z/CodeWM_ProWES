"""Pure rules for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) results in a win.

    A win occurs when there are five or more stones of the same color
    in a row horizontally, vertically, or diagonally.

    Args:
        board: The board instance to check.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if the placement results in a win (at least 5 in a line),
        False otherwise.
    """
    # Define the four directions to check: horizontal, vertical, diagonal down-right, diagonal up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    # For each direction, count consecutive stones including the newly placed one
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found at least 5 stones in a line, return True
        if count >= 5:
            return True
            
    return False