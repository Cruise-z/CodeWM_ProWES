"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions:
    - Horizontal (left to right)
    - Vertical (top to bottom)
    - Diagonal down-right (top-left to bottom-right)
    - Diagonal up-right (bottom-left to top-right)

    The function counts including the newly placed stone.

    Args:
        board: The game board object.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone is being placed.

    Returns:
        True if there are 5 or more contiguous stones belonging to the same player
        in any direction, False otherwise.
    """
    # Define four direction vectors: horizontal, vertical, and two diagonals
    directions: List[Tuple[int, int]] = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for dr, dc in directions:
        count = 1  # Count includes the newly placed stone

        # Count in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Count in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        if count >= 5:
            return True

    return False