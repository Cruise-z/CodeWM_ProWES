"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, and two diagonals.
    The new stone is included in the count.

    Args:
        board: The game board where the move is being made.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone is being placed.

    Returns:
        True if there are 5 or more contiguous stones belonging to player
        in any direction, False otherwise.
    """
    if not board.in_bounds(row, col):
        return False

    # Define the four directions: horizontal, vertical, and two diagonals
    directions: List[Tuple[int, int]] = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    # For each direction, count consecutive stones (including the new one)
    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone

        # Count in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col

        # Count in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col

        # If we have 5 or more, we have a win
        if count >= 5:
            return True

    return False