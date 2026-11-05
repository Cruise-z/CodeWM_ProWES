"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal,
    vertical, diagonal down-right, and diagonal up-right.

    Args:
        board: The board instance to examine.
        row: The row index where the stone is to be placed.
        col: The column index where the stone is to be placed.
        player: The player whose stone is being placed.

    Returns:
        True if placing the stone creates a line of five or more stones in any
        of the four directions, False otherwise.

    Note:
        The function assumes that the cell at (row, col) is empty before the
        stone placement. It counts the newly placed stone in the total count.
    """
    # Define the four directional vectors: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for dr, dc in directions:
        count = 1  # Count the newly placed stone

        # Check in the positive direction (from the placed stone)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check in the negative direction (from the placed stone)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        if count >= 5:
            return True

    return False