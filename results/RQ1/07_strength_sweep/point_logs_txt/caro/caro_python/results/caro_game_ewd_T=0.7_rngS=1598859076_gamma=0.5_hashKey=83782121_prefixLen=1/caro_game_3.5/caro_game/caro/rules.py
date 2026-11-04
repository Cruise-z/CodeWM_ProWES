"""Pure rules implementation for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions: horizontal, vertical,
    diagonal down-right, and diagonal up-right. The count includes the newly
    placed stone at (row, col).

    Args:
        board: The game board to analyze.
        row: The row coordinate of the recently placed stone.
        col: The column coordinate of the recently placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones of the same player
        in any of the four directions; False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for delta_row, delta_col in directions:
        count = 1  # Start counting the placed stone itself

        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we found 5 or more stones in a row, return True
        if count >= 5:
            return True

    return False