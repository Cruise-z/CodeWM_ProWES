"""Pure rules for determining game outcomes in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to count the total connected
    stones including the placed one. It returns True if any direction has 5 or
    more stones in a line.

    Args:
        board: The board where the stone is to be placed.
        row: The row index where the stone is to be placed.
        col: The column index where the stone is to be placed.
        player: The player placing the stone.

    Returns:
        True if a line of 5 or more stones is formed in any direction,
        False otherwise.
    """
    if not board.in_bounds(row, col):
        return False

    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Right
        (1, 0),   # Down
        (1, 1),   # Down-Right
        (-1, 1)   # Up-Right
    )

    # Check each direction
    for dr, dc in directions:
        count = 1  # Start with 1 to count the placed stone

        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we have 5 or more, we've won
        if count >= 5:
            return True

    return False