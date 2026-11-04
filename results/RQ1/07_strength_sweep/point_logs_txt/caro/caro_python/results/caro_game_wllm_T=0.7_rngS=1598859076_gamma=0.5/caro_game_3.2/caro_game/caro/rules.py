"""Pure rules for detecting wins in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) results in a line of 5+ stones.

    Checks all four principal directions: horizontal, vertical, diagonal-down-right,
    and diagonal-up-right. The count includes the newly placed stone.

    Args:
        board: The game board to check.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the placement creates a line of 5 or more stones, False otherwise.
    """
    # Define the four principal directions: (row_delta, col_delta)
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    )

    # Check each direction
    for d_row, d_col in directions:
        count = 1  # Start with 1 for the newly placed stone
        
        # Check in the positive direction
        r, c = row + d_row, col + d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += d_row
            c += d_col
            
        # Check in the negative direction
        r, c = row - d_row, col - d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= d_row
            c -= d_col
            
        # If we have 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False