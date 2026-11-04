"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, and two diagonals.
    The count includes the newly placed stone.

    Args:
        board: The game board instance.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player placing the stone.

    Returns:
        True if there are 5 or more consecutive stones of the same player
        in any of the four directions, False otherwise.
    """
    # Define the four directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone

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

        if count >= 5:
            return True

    return False