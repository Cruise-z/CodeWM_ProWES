"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone creates five or more contiguous stones in any direction.

    This function evaluates all four principal directions from the given position:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), and diagonal up-right (-1,1).
    It counts the number of contiguous stones including the newly placed one,
    and returns True if this count reaches five or more.

    Args:
        board: The game board to evaluate.
        row: The row index of the new stone's placement.
        col: The column index of the new stone's placement.
        player: The player placing the new stone.

    Returns:
        True if there are five or more contiguous stones of the same player
        in any of the four principal directions, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal (down-right)
        (-1, 1),  # Diagonal (up-right)
    ]

    # For each direction, count contiguous stones including the new one
    for dr, dc in directions:
        count = 1  # Count the new stone itself

        # Count in the forward direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Count in the backward direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we found five or more contiguous stones, return early
        if count >= 5:
            return True

    return False