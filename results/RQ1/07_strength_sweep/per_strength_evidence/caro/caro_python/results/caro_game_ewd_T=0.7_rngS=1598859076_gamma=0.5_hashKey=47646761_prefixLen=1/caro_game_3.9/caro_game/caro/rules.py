"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone creates five or more in a row.

    This function examines the board to see if adding a stone at the specified
    position creates a continuous line of the player's stones in any of the
    four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right.

    Args:
        board: The game board to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if there are five or more stones of the same player in a line
        through the new stone in any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal (down-right)
        (-1, 1),  # Diagonal (up-right)
    ]

    for dr, dc in directions:
        count = 1  # Count the new stone itself

        # Count stones in the positive direction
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

        # If we found five or more stones in a line, return True
        if count >= 5:
            return True

    return False