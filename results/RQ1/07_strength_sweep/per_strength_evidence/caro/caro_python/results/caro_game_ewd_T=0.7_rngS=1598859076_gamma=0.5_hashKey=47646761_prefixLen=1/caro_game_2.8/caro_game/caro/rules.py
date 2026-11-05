"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal,
    vertical, diagonal down-right, diagonal up-right) from the given position
    to count how many consecutive stones belong to the same player, including
    the newly placed one. It returns True if the total count is at least 5.

    Args:
        board: The game board to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if there are 5 or more stones in a line (including the new one),
        False otherwise.

    Note:
        This function assumes the new stone is placed at (row, col) and
        only checks for lines passing through that position. It does not
        validate whether the position is valid or empty on the board.
        This is intended to be called after all validity checks have passed.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        # Count stones in the positive direction
        count = 1  # Start with the new stone
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Count stones in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we found at least 5 stones in a line, return True
        if count >= 5:
            return True

    return False