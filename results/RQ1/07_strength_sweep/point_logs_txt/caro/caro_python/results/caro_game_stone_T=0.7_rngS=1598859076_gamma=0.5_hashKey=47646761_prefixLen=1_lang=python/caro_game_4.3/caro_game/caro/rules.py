"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone creates five or more in a row.

    This function examines the four principal directions from the
    given position (row, col) to count contiguous stones of the same
    player, including the newly placed one.

    Args:
        board: The game board to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if there are five or more contiguous stones of the same
        player in any of the four principal directions, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    ]

    for dr, dc in directions:
        # Count stones in the forward direction
        count = 1  # Count the new stone itself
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

        # If we found five or more stones in a row, return True
        if count >= 5:
            return True

    return False