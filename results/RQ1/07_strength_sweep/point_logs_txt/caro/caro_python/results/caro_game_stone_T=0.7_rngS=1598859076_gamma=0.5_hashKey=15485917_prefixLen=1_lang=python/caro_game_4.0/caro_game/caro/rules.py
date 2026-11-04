"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    It counts the number of consecutive stones including the newly placed one,
    and returns True if this count reaches 5 or more in any direction.

    Args:
        board: The current board state.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player placing the stone.

    Returns:
        True if a line of 5 or more stones is formed, False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal down-right, diagonal up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal
        (1, 0),   # vertical
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    )

    # For each direction, we'll count the consecutive stones in both directions
    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone

        # Check in the positive direction (from the placed stone outward)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check in the negative direction (from the placed stone backward)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we have 5 or more stones in this line, return True
        if count >= 5:
            return True

    return False