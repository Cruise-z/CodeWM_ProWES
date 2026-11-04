"""Pure rules for the Caro game implementation."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal,
    vertical, diagonal-down-right, diagonal-up-right) from the given position
    and determines whether any of those directions contains a contiguous
    sequence of the player's stones that is at least five long.

    Args:
        board: The game board to analyze.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if the placement results in a line of 5 or more stones,
        False otherwise.

    Note:
        - The count includes the newly placed stone.
        - Only checks the four principal directions.
        - Reads board state using in_bounds and get_cell methods,
          and does not mutate anything.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for delta_row, delta_col in directions:
        count = 1  # Start counting with the new stone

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